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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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

    public void createCtts(Track track, u3a u3aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        tt2 tt2Var = null;
        for (int i : sampleCompositions) {
            if (tt2Var == null || tt2Var.b != i) {
                tt2Var = new tt2(1, i);
                arrayList.add(tt2Var);
            } else {
                tt2Var.a++;
            }
        }
        ut2 ut2Var = new ut2("ctts");
        ut2Var.e = Collections.EMPTY_LIST;
        xr1.s(pb4.c(ut2.f, ut2Var, ut2Var, arrayList));
        ut2Var.e = arrayList;
        u3aVar.a(ut2Var);
    }

    public gh4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        gh4 gh4Var = new gh4("ftyp");
        List list = Collections.EMPTY_LIST;
        gh4Var.a = "isom";
        gh4Var.b = 512L;
        gh4Var.c = linkedList;
        return gh4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        gh4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public gp7 createMovieBox(Mp4Movie mp4Movie) {
        gp7 gp7Var = new gp7("moov");
        hp7 hp7Var = new hp7("mvhd");
        hp7Var.r = 1.0d;
        hp7Var.s = 1.0f;
        mt6 mt6Var = mt6.j;
        hp7Var.w = mt6Var;
        Date date = new Date();
        xr1.s(pb4.c(hp7.R, hp7Var, hp7Var, date));
        hp7Var.e = date;
        long j = 4294967296L;
        if (cwe.a(date) >= 4294967296L) {
            hp7Var.h();
        }
        Date date2 = new Date();
        xr1.s(pb4.c(hp7.S, hp7Var, hp7Var, date2));
        hp7Var.f = date2;
        if (cwe.a(date2) >= 4294967296L) {
            hp7Var.h();
        }
        xr1.s(pb4.c(hp7.V, hp7Var, hp7Var, mt6Var));
        hp7Var.w = mt6Var;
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
        xr1.s(pb4.c(hp7.U, hp7Var, hp7Var, new Long(j2)));
        hp7Var.n = j2;
        if (j2 >= j4) {
            hp7Var.h();
        }
        xr1.s(pb4.c(hp7.T, hp7Var, hp7Var, new Long(timescale)));
        hp7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        xr1.s(pb4.c(hp7.W, hp7Var, hp7Var, new Long(size2)));
        hp7Var.x = size2;
        gp7Var.a(hp7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            gp7Var.a(createTrackBox(track3, mp4Movie));
        }
        return gp7Var;
    }

    public vz0 createStbl(Track track) {
        u3a u3aVar = new u3a("stbl");
        createStsd(track, u3aVar);
        createStts(track, u3aVar);
        createCtts(track, u3aVar);
        createStss(track, u3aVar);
        createStsc(track, u3aVar);
        createStsz(track, u3aVar);
        createStco(track, u3aVar);
        return u3aVar;
    }

    public void createStco(Track track, u3a u3aVar) {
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
        fcb fcbVar = new fcb("stco");
        fcbVar.f = new long[0];
        xr1.s(pb4.c(fcb.n, fcbVar, fcbVar, jArr));
        fcbVar.f = jArr;
        u3aVar.a(fcbVar);
    }

    public void createStsc(Track track, u3a u3aVar) {
        w3a w3aVar = new w3a("stsc");
        w3aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        xr1.s(pb4.c(w3a.h, w3aVar, w3aVar, linkedList));
        w3aVar.e = linkedList;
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
                    xr1.s(pb4.b(w3a.f, w3aVar, w3aVar));
                    w3aVar.e.add(new v3a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        u3aVar.a(w3aVar);
    }

    public void createStsd(Track track, u3a u3aVar) {
        u3aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, u3a u3aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        ctb ctbVar = new ctb("stss");
        xr1.s(pb4.c(ctb.h, ctbVar, ctbVar, syncSamples));
        ctbVar.e = syncSamples;
        u3aVar.a(ctbVar);
    }

    public void createStsz(Track track, u3a u3aVar) {
        s3a s3aVar = new s3a("stsz");
        s3aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        xr1.s(pb4.c(s3a.s, s3aVar, s3aVar, jArr));
        s3aVar.f = jArr;
        u3aVar.a(s3aVar);
    }

    public void createStts(Track track, u3a u3aVar) {
        ArrayList arrayList = new ArrayList();
        r4c r4cVar = null;
        for (long j : track.getSampleDurations()) {
            if (r4cVar == null || r4cVar.b != j) {
                r4cVar = new r4c(1L, j);
                arrayList.add(r4cVar);
            } else {
                r4cVar.a++;
            }
        }
        s4c s4cVar = new s4c("stts");
        s4cVar.e = Collections.EMPTY_LIST;
        xr1.s(pb4.c(s4c.f, s4cVar, s4cVar, arrayList));
        s4cVar.e = arrayList;
        u3aVar.a(s4cVar);
    }

    public pec createTrackBox(Track track, Mp4Movie mp4Movie) {
        pec pecVar = new pec("trak");
        uec uecVar = new uec("tkhd");
        mt6 mt6Var = mt6.j;
        uecVar.x = mt6Var;
        yja c = pb4.c(uec.a0, uecVar, uecVar, new Boolean(true));
        ym9.a().getClass();
        ym9.b(c);
        uecVar.g(uecVar.d() | 1);
        yja c2 = pb4.c(uec.b0, uecVar, uecVar, new Boolean(true));
        ym9.a().getClass();
        ym9.b(c2);
        uecVar.g(uecVar.d() | 2);
        yja c3 = pb4.c(uec.c0, uecVar, uecVar, new Boolean(true));
        ym9.a().getClass();
        ym9.b(c3);
        uecVar.g(uecVar.d() | 4);
        if (track.isAudio()) {
            xr1.s(pb4.c(uec.X, uecVar, uecVar, mt6Var));
            uecVar.x = mt6Var;
        } else {
            mt6 matrix = mp4Movie.getMatrix();
            xr1.s(pb4.c(uec.X, uecVar, uecVar, matrix));
            uecVar.x = matrix;
        }
        xr1.s(pb4.c(uec.V, uecVar, uecVar, new Integer(0)));
        uecVar.s = 0;
        Date creationTime = track.getCreationTime();
        xr1.s(pb4.c(uec.Q, uecVar, uecVar, creationTime));
        uecVar.e = creationTime;
        if (cwe.a(creationTime) >= 4294967296L) {
            uecVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        xr1.s(pb4.c(uec.T, uecVar, uecVar, new Long(timescale)));
        uecVar.n = timescale;
        if (timescale >= 4294967296L) {
            uecVar.g(1);
        }
        double height = track.getHeight();
        xr1.s(pb4.c(uec.Z, uecVar, uecVar, new Double(height)));
        uecVar.E = height;
        double width = track.getWidth();
        xr1.s(pb4.c(uec.Y, uecVar, uecVar, new Double(width)));
        uecVar.y = width;
        xr1.s(pb4.c(uec.U, uecVar, uecVar, new Integer(0)));
        uecVar.r = 0;
        Date date = new Date();
        xr1.s(pb4.c(uec.R, uecVar, uecVar, date));
        uecVar.f = date;
        if (cwe.a(date) >= 4294967296L) {
            uecVar.h();
        }
        long trackId = track.getTrackId() + 1;
        xr1.s(pb4.c(uec.S, uecVar, uecVar, new Long(trackId)));
        uecVar.h = trackId;
        float volume = track.getVolume();
        xr1.s(pb4.c(uec.W, uecVar, uecVar, new Float(volume)));
        uecVar.w = volume;
        pecVar.a(uecVar);
        l93 l93Var = new l93("mdia", (byte) 2);
        pecVar.a(l93Var);
        a07 a07Var = new a07("mdhd");
        a07Var.e = new Date();
        a07Var.f = new Date();
        a07Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        xr1.s(pb4.c(a07.F, a07Var, a07Var, creationTime2));
        a07Var.e = creationTime2;
        long duration = track.getDuration();
        xr1.s(pb4.c(a07.H, a07Var, a07Var, new Long(duration)));
        a07Var.n = duration;
        long timeScale = track.getTimeScale();
        xr1.s(pb4.c(a07.G, a07Var, a07Var, new Long(timeScale)));
        a07Var.h = timeScale;
        xr1.s(pb4.c(a07.I, a07Var, a07Var, "eng"));
        a07Var.r = "eng";
        l93Var.a(a07Var);
        gl5 gl5Var = new gl5("hdlr");
        gl5Var.f = null;
        gl5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        xr1.s(pb4.c(gl5.y, gl5Var, gl5Var, str));
        gl5Var.f = str;
        String handler = track.getHandler();
        xr1.s(pb4.c(gl5.E, gl5Var, gl5Var, handler));
        gl5Var.e = handler;
        l93Var.a(gl5Var);
        l93 l93Var2 = new l93("minf", (byte) 3);
        l93Var2.a(track.getMediaHeaderBox());
        l93 l93Var3 = new l93("dinf", (byte) 0);
        l93 l93Var4 = new l93("dref", (byte) 1);
        l93Var3.a(l93Var4);
        k93 k93Var = new k93("url ");
        k93Var.g(1);
        l93Var4.a(k93Var);
        l93Var2.a(l93Var3);
        l93Var2.a(createStbl(track));
        l93Var.a(l93Var2);
        return pecVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        bm.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
    private static class InterleaveChunkMdat implements vz0 {
        private long contentSize;
        private long dataOffset;
        private dy2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // vz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(p06.e("mdat"));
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

        @Override // vz0
        public dy2 getParent() {
            return this.parent;
        }

        @Override // vz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // vz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // vz0
        public void setParent(dy2 dy2Var) {
            this.parent = dy2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(w93 w93Var, ByteBuffer byteBuffer, long j, e01 e01Var) {
        }
    }

    public void createSidx(Track track, u3a u3aVar) {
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
