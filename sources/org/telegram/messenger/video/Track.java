package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private p3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private ms9 sampleDescriptionBox;
    private long[] sampleDurations;
    private LinkedList<Integer> syncSamples;
    private int timeScale;
    private long trackId;
    private float volume;
    private int width;
    private ArrayList<Sample> samples = new ArrayList<>();
    private long duration = 0;
    private Date creationTime = new Date();
    private ArrayList<SamplePresentationTime> samplePresentationTimes = new ArrayList<>();
    private boolean first = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    static class SamplePresentationTime {
        private long dt;
        private int index;
        private long presentationTime;

        public SamplePresentationTime(int i, long j) {
            this.index = i;
            this.presentationTime = j;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        samplingFrequencyIndexMap = hashMap;
        hashMap.put(96000, 0);
        samplingFrequencyIndexMap.put(88200, 1);
        samplingFrequencyIndexMap.put(64000, 2);
        samplingFrequencyIndexMap.put(48000, 3);
        samplingFrequencyIndexMap.put(44100, 4);
        samplingFrequencyIndexMap.put(32000, 5);
        samplingFrequencyIndexMap.put(24000, 6);
        samplingFrequencyIndexMap.put(22050, 7);
        samplingFrequencyIndexMap.put(Integer.valueOf(kd1.AUDIO_CONTENT_SAMPLING_RATE), 8);
        samplingFrequencyIndexMap.put(12000, 9);
        samplingFrequencyIndexMap.put(11025, 10);
        samplingFrequencyIndexMap.put(8000, 11);
    }

    public Track(int i, MediaFormat mediaFormat, boolean z) {
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        this.syncSamples = null;
        this.volume = 0.0f;
        this.trackId = i;
        this.isAudio = z;
        if (z) {
            this.volume = 1.0f;
            this.timeScale = mediaFormat.getInteger("sample-rate");
            this.handler = "soun";
            this.headerBox = new qma("smhd");
            this.sampleDescriptionBox = new ms9();
            m50 m50Var = new m50("mp4a");
            m50Var.f = mediaFormat.getInteger("channel-count");
            m50Var.n = mediaFormat.getInteger("sample-rate");
            m50Var.h = (byte) 16;
            rt3 rt3Var = new rt3("esds");
            qt3 qt3Var = new qt3();
            qt3Var.i = 0;
            qt3Var.o = new ArrayList();
            qt3Var.d = 0;
            qr9 qr9Var = new qr9();
            qr9Var.d = 2;
            qt3Var.n = qr9Var;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            z83 z83Var = new z83();
            z83Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                z83Var.d = jq7.p1;
            } else {
                z83Var.d = 64;
            }
            z83Var.e = 5;
            z83Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                z83Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                z83Var.h = 96000L;
            }
            z83Var.i = this.timeScale;
            v50 v50Var = new v50();
            v50Var.e = 2;
            v50Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) m50Var.n)).intValue();
            v50Var.h = m50Var.f;
            z83Var.j = v50Var;
            qt3Var.m = z83Var;
            ByteBuffer allocate = ByteBuffer.allocate(qt3Var.c());
            o1i.f(3, allocate);
            allocate.put((byte) ((qt3Var.c() - 2) & jq7.d4));
            o1i.d(qt3Var.d, allocate);
            allocate.put((byte) (((qt3Var.e << 7) | (qt3Var.f << 6) | (qt3Var.g << 5) | (qt3Var.h & 31)) & jq7.d4));
            if (qt3Var.e > 0) {
                o1i.d(qt3Var.k, allocate);
            }
            if (qt3Var.f > 0) {
                allocate.put((byte) (qt3Var.i & jq7.d4));
                allocate.put(afi.a(qt3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (qt3Var.g > 0) {
                o1i.d(qt3Var.l, allocate);
            }
            z83 z83Var2 = qt3Var.m;
            v50 v50Var2 = z83Var2.j;
            if (v50Var2 == null) {
                i3 = i2;
            } else {
                if (v50Var2.e != 2) {
                    o4g.c("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            o1i.f(4, allocate2);
            v50 v50Var3 = z83Var2.j;
            if (v50Var3 == null) {
                i4 = i2;
            } else {
                if (v50Var3.e != 2) {
                    o4g.c("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & jq7.d4));
            allocate2.put((byte) (z83Var2.d & jq7.d4));
            allocate2.put((byte) (((z83Var2.e << 2) | (z83Var2.f << 1) | 1) & jq7.d4));
            o1i.e(z83Var2.g, allocate2);
            allocate2.putInt((int) z83Var2.h);
            allocate2.putInt((int) z83Var2.i);
            v50 v50Var4 = z83Var2.j;
            if (v50Var4 != null) {
                if (v50Var4.e != 2) {
                    o4g.c("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                o1i.f(5, allocate3);
                if (v50Var4.e != 2) {
                    o4g.c("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                qu7 qu7Var = new qu7(allocate3, (byte) 2);
                qu7Var.c(v50Var4.e, 5);
                qu7Var.c(v50Var4.f, 4);
                if (v50Var4.f == 15) {
                    o4g.c("can't serialize that yet");
                    throw null;
                }
                qu7Var.c(v50Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            qr9 qr9Var2 = qt3Var.n;
            qr9Var2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            o1i.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (qr9Var2.d & jq7.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            op1.q(u84.c(e2.h, rt3Var, rt3Var, allocate));
            rt3Var.e = allocate;
            m50Var.a(rt3Var);
            this.sampleDescriptionBox.a(m50Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        fnf fnfVar = new fnf("vmhd");
        fnfVar.e = 0;
        fnfVar.f = new int[3];
        fnfVar.g(1);
        this.headerBox = fnfVar;
        this.sampleDescriptionBox = new ms9();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                fsf fsfVar = new fsf("mp4v");
                fsfVar.f = this.width;
                fsfVar.h = this.height;
                this.sampleDescriptionBox.a(fsfVar);
                return;
            }
            if (!string2.equals("video/hevc") || mediaFormat.getByteBuffer("csd-0") == null) {
                return;
            }
            byte[] array = mediaFormat.getByteBuffer("csd-0").array();
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < array.length; i9++) {
                if (i8 == 3 && array[i9] == 1) {
                    if (i6 == -1) {
                        i6 = i9 - 3;
                    } else if (i7 == -1) {
                        i7 = i9 - 3;
                    } else if (i5 == -1) {
                        i5 = i9 - 3;
                    }
                }
                i8 = array[i9] == 0 ? i8 + 1 : 0;
            }
            byte[] bArr2 = new byte[i7 - 4];
            byte[] bArr3 = new byte[(i5 - i7) - 4];
            byte[] bArr4 = new byte[(array.length - i5) - 4];
            for (int i10 = 0; i10 < array.length; i10++) {
                if (i10 < i7) {
                    int i11 = i10 - 4;
                    if (i11 >= 0) {
                        bArr2[i11] = array[i10];
                    }
                } else if (i10 < i5) {
                    int i12 = (i10 - i7) - 4;
                    if (i12 >= 0) {
                        bArr3[i12] = array[i10];
                    }
                } else {
                    int i13 = (i10 - i5) - 4;
                    if (i13 >= 0) {
                        bArr4[i13] = array[i10];
                    }
                }
            }
            try {
                fsf parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        fsf fsfVar2 = new fsf("avc1");
        fsfVar2.f = this.width;
        fsfVar2.h = this.height;
        ge0 ge0Var = new ge0("avcC");
        he0 he0Var = new he0();
        he0Var.f = new ArrayList();
        he0Var.g = new ArrayList();
        he0Var.h = true;
        he0Var.i = 1;
        he0Var.j = 0;
        he0Var.k = 0;
        he0Var.l = new ArrayList();
        he0Var.m = 63;
        he0Var.n = 7;
        he0Var.o = 31;
        he0Var.p = 31;
        he0Var.q = 31;
        ge0Var.a = he0Var;
        if (mediaFormat.getByteBuffer("csd-0") != null) {
            ArrayList arrayList = new ArrayList();
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
            byteBuffer.position(4);
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            arrayList.add(bArr);
            ArrayList arrayList2 = new ArrayList();
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
            byteBuffer2.position(4);
            byte[] bArr5 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr5);
            arrayList2.add(bArr5);
            op1.q(u84.c(ge0.h, ge0Var, ge0Var, arrayList));
            ge0Var.a.f = arrayList;
            op1.q(u84.c(ge0.n, ge0Var, ge0Var, arrayList2));
            ge0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                ge0Var.d(1);
            } else if (integer == 32) {
                ge0Var.d(2);
            } else if (integer == 4) {
                ge0Var.d(11);
            } else if (integer == 8) {
                ge0Var.d(12);
            } else if (integer == 16) {
                ge0Var.d(13);
            } else if (integer == 64) {
                ge0Var.d(21);
            } else if (integer == 128) {
                ge0Var.d(22);
            } else if (integer == 256) {
                ge0Var.d(3);
            } else if (integer == 512) {
                ge0Var.d(31);
            } else if (integer == 1024) {
                ge0Var.d(32);
            } else if (integer == 2048) {
                ge0Var.d(4);
            } else if (integer == 4096) {
                ge0Var.d(41);
            } else if (integer == 8192) {
                ge0Var.d(42);
            } else if (integer == 16384) {
                ge0Var.d(5);
            } else if (integer == 32768) {
                ge0Var.d(51);
            } else if (integer == 65536) {
                ge0Var.d(52);
            } else if (integer == 2) {
                ge0Var.d(27);
            }
        } else {
            ge0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                ge0Var.e(66);
            } else if (integer2 == 2) {
                ge0Var.e(77);
            } else if (integer2 == 4) {
                ge0Var.e(88);
            } else if (integer2 == 8) {
                ge0Var.e(100);
            } else if (integer2 == 16) {
                ge0Var.e(jq7.u1);
            } else if (integer2 == 32) {
                ge0Var.e(jq7.G1);
            } else if (integer2 == 64) {
                ge0Var.e(jq7.S3);
            }
        } else {
            ge0Var.e(100);
        }
        op1.q(u84.c(ge0.s, ge0Var, ge0Var, new Integer(-1)));
        ge0Var.a.j = -1;
        op1.q(u84.c(ge0.w, ge0Var, ge0Var, new Integer(-1)));
        ge0Var.a.k = -1;
        op1.q(u84.c(ge0.r, ge0Var, ge0Var, new Integer(-1)));
        ge0Var.a.i = -1;
        op1.q(u84.c(ge0.b, ge0Var, ge0Var, new Integer(1)));
        ge0Var.a.a = 1;
        op1.q(u84.c(ge0.f, ge0Var, ge0Var, new Integer(3)));
        ge0Var.a.e = 3;
        ya3 ya3Var = ge0.d;
        op1.q(u84.c(ya3Var, ge0Var, ge0Var, new Integer(0)));
        ge0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            ge0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            op1.q(u84.c(ya3Var, ge0Var, ge0Var, new Integer(i14)));
            ge0Var.a.c = i14;
            ge0Var.d(bArr[3] & 255);
        }
        fsfVar2.a(ge0Var);
        this.sampleDescriptionBox.a(fsfVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$prepare$0(SamplePresentationTime samplePresentationTime, SamplePresentationTime samplePresentationTime2) {
        if (samplePresentationTime.presentationTime > samplePresentationTime2.presentationTime) {
            return 1;
        }
        return samplePresentationTime.presentationTime < samplePresentationTime2.presentationTime ? -1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
    
        if ((r8.flags & 1) == 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addSample(long j, MediaCodec.BufferInfo bufferInfo) {
        boolean z = this.isAudio ? false : true;
        this.samples.add(new Sample(j, bufferInfo.size));
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList != null && z) {
            linkedList.add(Integer.valueOf(this.samples.size()));
        }
        ArrayList<SamplePresentationTime> arrayList = this.samplePresentationTimes;
        arrayList.add(new SamplePresentationTime(arrayList.size(), ((bufferInfo.presentationTimeUs * this.timeScale) + 500000) / 1000000));
    }

    public Date getCreationTime() {
        return this.creationTime;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getHandler() {
        return this.handler;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLastFrameTimestamp() {
        return (((this.duration - this.sampleDurations[r2.length - 1]) * 1000000) - 500000) / this.timeScale;
    }

    public p3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public ms9 getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    public ArrayList<Sample> getSamples() {
        return this.samples;
    }

    public long[] getSyncSamples() {
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        long[] jArr = new long[this.syncSamples.size()];
        for (int i = 0; i < this.syncSamples.size(); i++) {
            jArr[i] = this.syncSamples.get(i).intValue();
        }
        return jArr;
    }

    public int getTimeScale() {
        return this.timeScale;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public float getVolume() {
        return this.volume;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAudio() {
        return this.isAudio;
    }

    public void prepare() {
        int i;
        long j;
        long j2 = 0;
        this.duration = 0L;
        ArrayList arrayList = new ArrayList(this.samplePresentationTimes);
        Collections.sort(this.samplePresentationTimes, new a(false ? 1 : 0));
        this.sampleDurations = new long[this.samplePresentationTimes.size()];
        long j3 = Long.MAX_VALUE;
        long j4 = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= this.samplePresentationTimes.size()) {
                break;
            }
            SamplePresentationTime samplePresentationTime = this.samplePresentationTimes.get(i2);
            long j5 = samplePresentationTime.presentationTime - j4;
            j4 = samplePresentationTime.presentationTime;
            this.sampleDurations[samplePresentationTime.index] = j5;
            if (samplePresentationTime.index != 0) {
                j = j2;
                this.duration += j5;
            } else {
                j = j2;
            }
            if (j5 > j && j5 < 2147483647L) {
                j3 = Math.min(j3, j5);
            }
            if (samplePresentationTime.index != i2) {
                z = true;
            }
            i2++;
            j2 = j;
            z = z;
        }
        long[] jArr = this.sampleDurations;
        if (jArr.length > 0) {
            jArr[0] = j3;
            this.duration += j3;
        }
        for (i = 1; i < arrayList.size(); i++) {
            ((SamplePresentationTime) arrayList.get(i)).dt = this.sampleDurations[i] + ((SamplePresentationTime) arrayList.get(i - 1)).dt;
        }
        if (z) {
            this.sampleCompositions = new int[this.samplePresentationTimes.size()];
            for (int i3 = 0; i3 < this.samplePresentationTimes.size(); i3++) {
                SamplePresentationTime samplePresentationTime2 = this.samplePresentationTimes.get(i3);
                this.sampleCompositions[samplePresentationTime2.index] = (int) (samplePresentationTime2.presentationTime - samplePresentationTime2.dt);
            }
        }
    }
}
