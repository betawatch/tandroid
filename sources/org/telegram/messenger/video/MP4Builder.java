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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    public void createCtts(Track track, ts9 ts9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        wq2 wq2Var = null;
        for (int i : sampleCompositions) {
            if (wq2Var == null || wq2Var.b != i) {
                wq2Var = new wq2(1, i);
                arrayList.add(wq2Var);
            } else {
                wq2Var.a++;
            }
        }
        xq2 xq2Var = new xq2("ctts");
        xq2Var.e = Collections.EMPTY_LIST;
        op1.q(u84.c(xq2.f, xq2Var, xq2Var, arrayList));
        xq2Var.e = arrayList;
        ts9Var.a(xq2Var);
    }

    public ge4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ge4 ge4Var = new ge4("ftyp");
        List list = Collections.EMPTY_LIST;
        ge4Var.a = "isom";
        ge4Var.b = 512L;
        ge4Var.c = linkedList;
        return ge4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ge4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public ki7 createMovieBox(Mp4Movie mp4Movie) {
        ki7 ki7Var = new ki7("moov");
        li7 li7Var = new li7("mvhd");
        li7Var.r = 1.0d;
        li7Var.s = 1.0f;
        on6 on6Var = on6.j;
        li7Var.w = on6Var;
        Date date = new Date();
        op1.q(u84.c(li7.U, li7Var, li7Var, date));
        li7Var.e = date;
        long j = 4294967296L;
        if (qsh.a(date) >= 4294967296L) {
            li7Var.h();
        }
        Date date2 = new Date();
        op1.q(u84.c(li7.V, li7Var, li7Var, date2));
        li7Var.f = date2;
        if (qsh.a(date2) >= 4294967296L) {
            li7Var.h();
        }
        op1.q(u84.c(li7.Y, li7Var, li7Var, on6Var));
        li7Var.w = on6Var;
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
        op1.q(u84.c(li7.X, li7Var, li7Var, new Long(j2)));
        li7Var.n = j2;
        if (j2 >= j4) {
            li7Var.h();
        }
        op1.q(u84.c(li7.W, li7Var, li7Var, new Long(timescale)));
        li7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        op1.q(u84.c(li7.Z, li7Var, li7Var, new Long(size2)));
        li7Var.x = size2;
        ki7Var.a(li7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            ki7Var.a(createTrackBox(track3, mp4Movie));
        }
        return ki7Var;
    }

    public qz0 createStbl(Track track) {
        ts9 ts9Var = new ts9("stbl");
        createStsd(track, ts9Var);
        createStts(track, ts9Var);
        createCtts(track, ts9Var);
        createStss(track, ts9Var);
        createStsc(track, ts9Var);
        createStsz(track, ts9Var);
        createStco(track, ts9Var);
        return ts9Var;
    }

    public void createStco(Track track, ts9 ts9Var) {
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
        oya oyaVar = new oya("stco");
        oyaVar.f = new long[0];
        op1.q(u84.c(oya.n, oyaVar, oyaVar, jArr));
        oyaVar.f = jArr;
        ts9Var.a(oyaVar);
    }

    public void createStsc(Track track, ts9 ts9Var) {
        vs9 vs9Var = new vs9("stsc");
        vs9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        op1.q(u84.c(vs9.h, vs9Var, vs9Var, linkedList));
        vs9Var.e = linkedList;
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
                    op1.q(u84.b(vs9.f, vs9Var, vs9Var));
                    vs9Var.e.add(new us9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        ts9Var.a(vs9Var);
    }

    public void createStsd(Track track, ts9 ts9Var) {
        ts9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, ts9 ts9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        jeb jebVar = new jeb("stss");
        op1.q(u84.c(jeb.h, jebVar, jebVar, syncSamples));
        jebVar.e = syncSamples;
        ts9Var.a(jebVar);
    }

    public void createStsz(Track track, ts9 ts9Var) {
        rs9 rs9Var = new rs9("stsz");
        rs9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        op1.q(u84.c(rs9.s, rs9Var, rs9Var, jArr));
        rs9Var.f = jArr;
        ts9Var.a(rs9Var);
    }

    public void createStts(Track track, ts9 ts9Var) {
        ArrayList arrayList = new ArrayList();
        vye vyeVar = null;
        for (long j : track.getSampleDurations()) {
            if (vyeVar == null || vyeVar.b != j) {
                vyeVar = new vye(1L, j);
                arrayList.add(vyeVar);
            } else {
                vyeVar.a++;
            }
        }
        wye wyeVar = new wye("stts");
        wyeVar.e = Collections.EMPTY_LIST;
        op1.q(u84.c(wye.f, wyeVar, wyeVar, arrayList));
        wyeVar.e = arrayList;
        ts9Var.a(wyeVar);
    }

    public i8f createTrackBox(Track track, Mp4Movie mp4Movie) {
        i8f i8fVar = new i8f("trak");
        n8f n8fVar = new n8f("tkhd");
        on6 on6Var = on6.j;
        n8fVar.x = on6Var;
        m7g c = u84.c(n8f.d0, n8fVar, n8fVar, new Boolean(true));
        uc9.a().getClass();
        uc9.b(c);
        n8fVar.g(n8fVar.d() | 1);
        m7g c2 = u84.c(n8f.e0, n8fVar, n8fVar, new Boolean(true));
        uc9.a().getClass();
        uc9.b(c2);
        n8fVar.g(n8fVar.d() | 2);
        m7g c3 = u84.c(n8f.f0, n8fVar, n8fVar, new Boolean(true));
        uc9.a().getClass();
        uc9.b(c3);
        n8fVar.g(n8fVar.d() | 4);
        if (track.isAudio()) {
            op1.q(u84.c(n8f.a0, n8fVar, n8fVar, on6Var));
            n8fVar.x = on6Var;
        } else {
            on6 matrix = mp4Movie.getMatrix();
            op1.q(u84.c(n8f.a0, n8fVar, n8fVar, matrix));
            n8fVar.x = matrix;
        }
        op1.q(u84.c(n8f.Y, n8fVar, n8fVar, new Integer(0)));
        n8fVar.s = 0;
        Date creationTime = track.getCreationTime();
        op1.q(u84.c(n8f.T, n8fVar, n8fVar, creationTime));
        n8fVar.e = creationTime;
        if (qsh.a(creationTime) >= 4294967296L) {
            n8fVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        op1.q(u84.c(n8f.W, n8fVar, n8fVar, new Long(timescale)));
        n8fVar.n = timescale;
        if (timescale >= 4294967296L) {
            n8fVar.g(1);
        }
        double height = track.getHeight();
        op1.q(u84.c(n8f.c0, n8fVar, n8fVar, new Double(height)));
        n8fVar.H = height;
        double width = track.getWidth();
        op1.q(u84.c(n8f.b0, n8fVar, n8fVar, new Double(width)));
        n8fVar.y = width;
        op1.q(u84.c(n8f.X, n8fVar, n8fVar, new Integer(0)));
        n8fVar.r = 0;
        Date date = new Date();
        op1.q(u84.c(n8f.U, n8fVar, n8fVar, date));
        n8fVar.f = date;
        if (qsh.a(date) >= 4294967296L) {
            n8fVar.h();
        }
        long trackId = track.getTrackId() + 1;
        op1.q(u84.c(n8f.V, n8fVar, n8fVar, new Long(trackId)));
        n8fVar.h = trackId;
        float volume = track.getVolume();
        op1.q(u84.c(n8f.Z, n8fVar, n8fVar, new Float(volume)));
        n8fVar.w = volume;
        i8fVar.a(n8fVar);
        d63 d63Var = new d63("mdia", (byte) 2);
        i8fVar.a(d63Var);
        au6 au6Var = new au6("mdhd");
        au6Var.e = new Date();
        au6Var.f = new Date();
        au6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        op1.q(u84.c(au6.I, au6Var, au6Var, creationTime2));
        au6Var.e = creationTime2;
        long duration = track.getDuration();
        op1.q(u84.c(au6.K, au6Var, au6Var, new Long(duration)));
        au6Var.n = duration;
        long timeScale = track.getTimeScale();
        op1.q(u84.c(au6.J, au6Var, au6Var, new Long(timeScale)));
        au6Var.h = timeScale;
        op1.q(u84.c(au6.L, au6Var, au6Var, "eng"));
        au6Var.r = "eng";
        d63Var.a(au6Var);
        bg5 bg5Var = new bg5("hdlr");
        bg5Var.f = null;
        bg5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        op1.q(u84.c(bg5.y, bg5Var, bg5Var, str));
        bg5Var.f = str;
        String handler = track.getHandler();
        op1.q(u84.c(bg5.H, bg5Var, bg5Var, handler));
        bg5Var.e = handler;
        d63Var.a(bg5Var);
        d63 d63Var2 = new d63("minf", (byte) 3);
        d63Var2.a(track.getMediaHeaderBox());
        d63 d63Var3 = new d63("dinf", (byte) 0);
        d63 d63Var4 = new d63("dref", (byte) 1);
        d63Var3.a(d63Var4);
        c63 c63Var = new c63("url ");
        c63Var.g(1);
        d63Var4.a(c63Var);
        d63Var2.a(d63Var3);
        d63Var2.a(createStbl(track));
        d63Var.a(d63Var2);
        return i8fVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        pm.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    private static class InterleaveChunkMdat implements qz0 {
        private long contentSize;
        private long dataOffset;
        private bv2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // qz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(cv5.e("mdat"));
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

        @Override // qz0
        public bv2 getParent() {
            return this.parent;
        }

        @Override // qz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // qz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // qz0
        public void setParent(bv2 bv2Var) {
            this.parent = bv2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(o63 o63Var, ByteBuffer byteBuffer, long j, zz0 zz0Var) {
        }
    }

    public void createSidx(Track track, ts9 ts9Var) {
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
