package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, dba dbaVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ew2 ew2Var = null;
        for (int i : sampleCompositions) {
            if (ew2Var == null || ew2Var.b != i) {
                ew2Var = new ew2(1, i);
                arrayList.add(ew2Var);
            } else {
                ew2Var.a++;
            }
        }
        fw2 fw2Var = new fw2("ctts");
        fw2Var.e = Collections.EMPTY_LIST;
        ds1.q(jg4.c(fw2.f, fw2Var, fw2Var, arrayList));
        fw2Var.e = arrayList;
        dbaVar.a(fw2Var);
    }

    public cm4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        cm4 cm4Var = new cm4("ftyp");
        List list = Collections.EMPTY_LIST;
        cm4Var.a = "isom";
        cm4Var.b = 512L;
        cm4Var.c = linkedList;
        return cm4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        cm4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public hv7 createMovieBox(Mp4Movie mp4Movie) {
        hv7 hv7Var = new hv7("moov");
        iv7 iv7Var = new iv7("mvhd");
        iv7Var.r = 1.0d;
        iv7Var.s = 1.0f;
        oz6 oz6Var = oz6.j;
        iv7Var.w = oz6Var;
        Date date = new Date();
        ds1.q(jg4.c(iv7.U, iv7Var, iv7Var, date));
        iv7Var.e = date;
        long j = 4294967296L;
        if (g6f.a(date) >= 4294967296L) {
            iv7Var.h();
        }
        Date date2 = new Date();
        ds1.q(jg4.c(iv7.V, iv7Var, iv7Var, date2));
        iv7Var.f = date2;
        if (g6f.a(date2) >= 4294967296L) {
            iv7Var.h();
        }
        ds1.q(jg4.c(iv7.Y, iv7Var, iv7Var, oz6Var));
        iv7Var.w = oz6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        ds1.q(jg4.c(iv7.X, iv7Var, iv7Var, new Long(j2)));
        iv7Var.n = j2;
        if (j2 >= j4) {
            iv7Var.h();
        }
        ds1.q(jg4.c(iv7.W, iv7Var, iv7Var, new Long(timescale)));
        iv7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        ds1.q(jg4.c(iv7.Z, iv7Var, iv7Var, new Long(size2)));
        iv7Var.x = size2;
        hv7Var.a(iv7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            hv7Var.a(createTrackBox(track3, mp4Movie));
        }
        return hv7Var;
    }

    public n11 createStbl(Track track) {
        dba dbaVar = new dba("stbl");
        createStsd(track, dbaVar);
        createStts(track, dbaVar);
        createCtts(track, dbaVar);
        createStss(track, dbaVar);
        createStsc(track, dbaVar);
        createStsz(track, dbaVar);
        createStco(track, dbaVar);
        return dbaVar;
    }

    public void createStco(Track track, dba dbaVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        dkb dkbVar = new dkb("stco");
        dkbVar.f = new long[0];
        ds1.q(jg4.c(dkb.n, dkbVar, dkbVar, jArr));
        dkbVar.f = jArr;
        dbaVar.a(dkbVar);
    }

    public void createStsc(Track track, dba dbaVar) {
        fba fbaVar = new fba("stsc");
        fbaVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        ds1.q(jg4.c(fba.h, fbaVar, fbaVar, linkedList));
        fbaVar.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    ds1.q(jg4.b(fba.f, fbaVar, fbaVar));
                    fbaVar.e.add(new eba(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        dbaVar.a(fbaVar);
    }

    public void createStsd(Track track, dba dbaVar) {
        dbaVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, dba dbaVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        z0c z0cVar = new z0c("stss");
        ds1.q(jg4.c(z0c.h, z0cVar, z0cVar, syncSamples));
        z0cVar.e = syncSamples;
        dbaVar.a(z0cVar);
    }

    public void createStsz(Track track, dba dbaVar) {
        bba bbaVar = new bba("stsz");
        bbaVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        ds1.q(jg4.c(bba.s, bbaVar, bbaVar, jArr));
        bbaVar.f = jArr;
        dbaVar.a(bbaVar);
    }

    public void createStts(Track track, dba dbaVar) {
        ArrayList arrayList = new ArrayList();
        occ occVar = null;
        for (long j : track.getSampleDurations()) {
            if (occVar == null || occVar.b != j) {
                occVar = new occ(1L, j);
                arrayList.add(occVar);
            } else {
                occVar.a++;
            }
        }
        pcc pccVar = new pcc("stts");
        pccVar.e = Collections.EMPTY_LIST;
        ds1.q(jg4.c(pcc.f, pccVar, pccVar, arrayList));
        pccVar.e = arrayList;
        dbaVar.a(pccVar);
    }

    public omc createTrackBox(Track track, Mp4Movie mp4Movie) {
        omc omcVar = new omc("trak");
        tmc tmcVar = new tmc("tkhd");
        oz6 oz6Var = oz6.j;
        tmcVar.x = oz6Var;
        qra c = jg4.c(tmc.d0, tmcVar, tmcVar, new Boolean(true));
        st9.a().getClass();
        st9.b(c);
        tmcVar.g(tmcVar.d() | 1);
        qra c2 = jg4.c(tmc.e0, tmcVar, tmcVar, new Boolean(true));
        st9.a().getClass();
        st9.b(c2);
        tmcVar.g(tmcVar.d() | 2);
        qra c3 = jg4.c(tmc.f0, tmcVar, tmcVar, new Boolean(true));
        st9.a().getClass();
        st9.b(c3);
        tmcVar.g(tmcVar.d() | 4);
        if (track.isAudio()) {
            ds1.q(jg4.c(tmc.a0, tmcVar, tmcVar, oz6Var));
            tmcVar.x = oz6Var;
        } else {
            oz6 matrix = mp4Movie.getMatrix();
            ds1.q(jg4.c(tmc.a0, tmcVar, tmcVar, matrix));
            tmcVar.x = matrix;
        }
        ds1.q(jg4.c(tmc.Y, tmcVar, tmcVar, new Integer(0)));
        tmcVar.s = 0;
        Date creationTime = track.getCreationTime();
        ds1.q(jg4.c(tmc.T, tmcVar, tmcVar, creationTime));
        tmcVar.e = creationTime;
        if (g6f.a(creationTime) >= 4294967296L) {
            tmcVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        ds1.q(jg4.c(tmc.W, tmcVar, tmcVar, new Long(timescale)));
        tmcVar.n = timescale;
        if (timescale >= 4294967296L) {
            tmcVar.g(1);
        }
        double height = track.getHeight();
        ds1.q(jg4.c(tmc.c0, tmcVar, tmcVar, new Double(height)));
        tmcVar.H = height;
        double width = track.getWidth();
        ds1.q(jg4.c(tmc.b0, tmcVar, tmcVar, new Double(width)));
        tmcVar.y = width;
        ds1.q(jg4.c(tmc.X, tmcVar, tmcVar, new Integer(0)));
        tmcVar.r = 0;
        Date date = new Date();
        ds1.q(jg4.c(tmc.U, tmcVar, tmcVar, date));
        tmcVar.f = date;
        if (g6f.a(date) >= 4294967296L) {
            tmcVar.h();
        }
        long trackId = track.getTrackId() + 1;
        ds1.q(jg4.c(tmc.V, tmcVar, tmcVar, new Long(trackId)));
        tmcVar.h = trackId;
        float volume = track.getVolume();
        ds1.q(jg4.c(tmc.Z, tmcVar, tmcVar, new Float(volume)));
        tmcVar.w = volume;
        omcVar.a(tmcVar);
        ac3 ac3Var = new ac3("mdia", (byte) 2);
        omcVar.a(ac3Var);
        d67 d67Var = new d67("mdhd");
        d67Var.e = new Date();
        d67Var.f = new Date();
        d67Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        ds1.q(jg4.c(d67.I, d67Var, d67Var, creationTime2));
        d67Var.e = creationTime2;
        long duration = track.getDuration();
        ds1.q(jg4.c(d67.K, d67Var, d67Var, new Long(duration)));
        d67Var.n = duration;
        long timeScale = track.getTimeScale();
        ds1.q(jg4.c(d67.J, d67Var, d67Var, new Long(timeScale)));
        d67Var.h = timeScale;
        ds1.q(jg4.c(d67.L, d67Var, d67Var, "eng"));
        d67Var.r = "eng";
        ac3Var.a(d67Var);
        uq5 uq5Var = new uq5("hdlr");
        uq5Var.f = null;
        uq5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        ds1.q(jg4.c(uq5.y, uq5Var, uq5Var, str));
        uq5Var.f = str;
        String handler = track.getHandler();
        ds1.q(jg4.c(uq5.H, uq5Var, uq5Var, handler));
        uq5Var.e = handler;
        ac3Var.a(uq5Var);
        ac3 ac3Var2 = new ac3("minf", (byte) 3);
        ac3Var2.a(track.getMediaHeaderBox());
        ac3 ac3Var3 = new ac3("dinf", (byte) 0);
        ac3 ac3Var4 = new ac3("dref", (byte) 1);
        ac3Var3.a(ac3Var4);
        zb3 zb3Var = new zb3("url ");
        zb3Var.g(1);
        ac3Var4.a(zb3Var);
        ac3Var2.a(ac3Var3);
        ac3Var2.a(createStbl(track));
        ac3Var.a(ac3Var2);
        return omcVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        cn.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (z2) {
            return this.fc.position();
        }
        return 0L;
    }

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    private static class InterleaveChunkMdat implements n11 {
        private long contentSize;
        private long dataOffset;
        private o03 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // n11
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(p66.e("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // n11
        public o03 getParent() {
            return this.parent;
        }

        @Override // n11
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // n11
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // n11
        public void setParent(o03 o03Var) {
            this.parent = o03Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(lc3 lc3Var, ByteBuffer byteBuffer, long j, w11 w11Var) {
        }
    }

    public void createSidx(Track track, dba dbaVar) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
