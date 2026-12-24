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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private o3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private waa sampleDescriptionBox;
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
    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        samplingFrequencyIndexMap.put(Integer.valueOf(tf1.AUDIO_CONTENT_SAMPLING_RATE), 8);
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
            this.headerBox = new s7b("smhd");
            this.sampleDescriptionBox = new waa();
            j60 j60Var = new j60("mp4a");
            j60Var.f = mediaFormat.getInteger("channel-count");
            j60Var.n = mediaFormat.getInteger("sample-rate");
            j60Var.h = (byte) 16;
            xz3 xz3Var = new xz3("esds");
            wz3 wz3Var = new wz3();
            wz3Var.i = 0;
            wz3Var.o = new ArrayList();
            wz3Var.d = 0;
            z9a z9aVar = new z9a();
            z9aVar.d = 2;
            wz3Var.n = z9aVar;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            xe3 xe3Var = new xe3();
            xe3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                xe3Var.d = j38.p1;
            } else {
                xe3Var.d = 64;
            }
            xe3Var.e = 5;
            xe3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                xe3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                xe3Var.h = 96000L;
            }
            xe3Var.i = this.timeScale;
            s60 s60Var = new s60();
            s60Var.e = 2;
            s60Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) j60Var.n)).intValue();
            s60Var.h = j60Var.f;
            xe3Var.j = s60Var;
            wz3Var.m = xe3Var;
            ByteBuffer allocate = ByteBuffer.allocate(wz3Var.c());
            uef.f(3, allocate);
            allocate.put((byte) ((wz3Var.c() - 2) & j38.d4));
            uef.d(wz3Var.d, allocate);
            allocate.put((byte) (((wz3Var.e << 7) | (wz3Var.f << 6) | (wz3Var.g << 5) | (wz3Var.h & 31)) & j38.d4));
            if (wz3Var.e > 0) {
                uef.d(wz3Var.k, allocate);
            }
            if (wz3Var.f > 0) {
                allocate.put((byte) (wz3Var.i & j38.d4));
                allocate.put(erf.a(wz3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (wz3Var.g > 0) {
                uef.d(wz3Var.l, allocate);
            }
            xe3 xe3Var2 = wz3Var.m;
            s60 s60Var2 = xe3Var2.j;
            if (s60Var2 == null) {
                i3 = i2;
            } else {
                if (s60Var2.e != 2) {
                    yid.d("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            uef.f(4, allocate2);
            s60 s60Var3 = xe3Var2.j;
            if (s60Var3 == null) {
                i4 = i2;
            } else {
                if (s60Var3.e != 2) {
                    yid.d("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & j38.d4));
            allocate2.put((byte) (xe3Var2.d & j38.d4));
            allocate2.put((byte) (((xe3Var2.e << 2) | (xe3Var2.f << 1) | 1) & j38.d4));
            uef.e(xe3Var2.g, allocate2);
            allocate2.putInt((int) xe3Var2.h);
            allocate2.putInt((int) xe3Var2.i);
            s60 s60Var4 = xe3Var2.j;
            if (s60Var4 != null) {
                if (s60Var4.e != 2) {
                    yid.d("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                uef.f(5, allocate3);
                if (s60Var4.e != 2) {
                    yid.d("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                s78 s78Var = new s78(allocate3, (byte) 2);
                s78Var.c(s60Var4.e, 5);
                s78Var.c(s60Var4.f, 4);
                if (s60Var4.f == 15) {
                    yid.d("can't serialize that yet");
                    throw null;
                }
                s78Var.c(s60Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            z9a z9aVar2 = wz3Var.n;
            z9aVar2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            uef.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (z9aVar2.d & j38.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            ds1.q(jg4.c(e2.h, xz3Var, xz3Var, allocate));
            xz3Var.e = allocate;
            j60Var.a(xz3Var);
            this.sampleDescriptionBox.a(j60Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        r1d r1dVar = new r1d("vmhd");
        r1dVar.e = 0;
        r1dVar.f = new int[3];
        r1dVar.g(1);
        this.headerBox = r1dVar;
        this.sampleDescriptionBox = new waa();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                m6d m6dVar = new m6d("mp4v");
                m6dVar.f = this.width;
                m6dVar.h = this.height;
                this.sampleDescriptionBox.a(m6dVar);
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
                m6d parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        m6d m6dVar2 = new m6d("avc1");
        m6dVar2.f = this.width;
        m6dVar2.h = this.height;
        hf0 hf0Var = new hf0("avcC");
        if0 if0Var = new if0();
        if0Var.f = new ArrayList();
        if0Var.g = new ArrayList();
        if0Var.h = true;
        if0Var.i = 1;
        if0Var.j = 0;
        if0Var.k = 0;
        if0Var.l = new ArrayList();
        if0Var.m = 63;
        if0Var.n = 7;
        if0Var.o = 31;
        if0Var.p = 31;
        if0Var.q = 31;
        hf0Var.a = if0Var;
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
            ds1.q(jg4.c(hf0.h, hf0Var, hf0Var, arrayList));
            hf0Var.a.f = arrayList;
            ds1.q(jg4.c(hf0.n, hf0Var, hf0Var, arrayList2));
            hf0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                hf0Var.d(1);
            } else if (integer == 32) {
                hf0Var.d(2);
            } else if (integer == 4) {
                hf0Var.d(11);
            } else if (integer == 8) {
                hf0Var.d(12);
            } else if (integer == 16) {
                hf0Var.d(13);
            } else if (integer == 64) {
                hf0Var.d(21);
            } else if (integer == 128) {
                hf0Var.d(22);
            } else if (integer == 256) {
                hf0Var.d(3);
            } else if (integer == 512) {
                hf0Var.d(31);
            } else if (integer == 1024) {
                hf0Var.d(32);
            } else if (integer == 2048) {
                hf0Var.d(4);
            } else if (integer == 4096) {
                hf0Var.d(41);
            } else if (integer == 8192) {
                hf0Var.d(42);
            } else if (integer == 16384) {
                hf0Var.d(5);
            } else if (integer == 32768) {
                hf0Var.d(51);
            } else if (integer == 65536) {
                hf0Var.d(52);
            } else if (integer == 2) {
                hf0Var.d(27);
            }
        } else {
            hf0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                hf0Var.e(66);
            } else if (integer2 == 2) {
                hf0Var.e(77);
            } else if (integer2 == 4) {
                hf0Var.e(88);
            } else if (integer2 == 8) {
                hf0Var.e(100);
            } else if (integer2 == 16) {
                hf0Var.e(j38.u1);
            } else if (integer2 == 32) {
                hf0Var.e(j38.G1);
            } else if (integer2 == 64) {
                hf0Var.e(j38.S3);
            }
        } else {
            hf0Var.e(100);
        }
        ds1.q(jg4.c(hf0.s, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.j = -1;
        ds1.q(jg4.c(hf0.w, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.k = -1;
        ds1.q(jg4.c(hf0.r, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.i = -1;
        ds1.q(jg4.c(hf0.b, hf0Var, hf0Var, new Integer(1)));
        hf0Var.a.a = 1;
        ds1.q(jg4.c(hf0.f, hf0Var, hf0Var, new Integer(3)));
        hf0Var.a.e = 3;
        up4 up4Var = hf0.d;
        ds1.q(jg4.c(up4Var, hf0Var, hf0Var, new Integer(0)));
        hf0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            hf0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            ds1.q(jg4.c(up4Var, hf0Var, hf0Var, new Integer(i14)));
            hf0Var.a.c = i14;
            hf0Var.d(bArr[3] & 255);
        }
        m6dVar2.a(hf0Var);
        this.sampleDescriptionBox.a(m6dVar2);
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

    public o3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public waa getSampleDescriptionBox() {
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
