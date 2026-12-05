// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class afb {
    public static oo3 A;
    public static final long[] y = {30000, 90000};
    public static String z;
    public final String b;
    public final yeb c;
    public final Runnable e;
    public oo3 f;
    public int g;
    public boolean h;
    public long l;
    public long m;
    public web n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public veb t;
    public ed1 u;
    public float v;
    public pn1 w;
    public mza x;
    public final Set a = DesugarCollections.synchronizedSet(new HashSet());
    public int d = -1;
    public final TreeMap i = new TreeMap();
    public final HashMap j = new HashMap();
    public long k = Long.MAX_VALUE;
    public final ArrayList s = new ArrayList();

    public afb(yeb yebVar, long j, long j2, Runnable runnable) {
        this.c = yebVar;
        this.e = runnable;
        this.l = j;
        this.m = j2;
        String str = yebVar.c() + "|" + j;
        this.b = str;
        if (str.equals(z)) {
            this.f = A;
        } else {
            new Thread(new l40((Object) this, j, j2, (Object) yebVar, (byte) 16), "StoryCaptions").start();
        }
    }

    public static int a(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0295 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] b(yeb yebVar, long j, long j2, long[] jArr, afb afbVar) {
        MediaExtractor mediaExtractor;
        Closeable closeable;
        long j3;
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        int integer;
        long j4;
        int dequeueOutputBuffer;
        MediaExtractor mediaExtractor2;
        String str;
        String str2;
        long j5;
        MediaCodec mediaCodec2;
        MediaCodec mediaCodec3;
        String str3 = "channel-count";
        String str4 = "sample-rate";
        long j6 = 1000;
        long max = Math.max(0L, j) * 1000;
        long j7 = j + 600000;
        if (j2 > j) {
            j7 = Math.min(j2, j7);
        }
        long j8 = j7 * 1000;
        MediaExtractor mediaExtractor3 = new MediaExtractor();
        MediaCodec mediaCodec4 = null;
        try {
            closeable = yebVar.h(mediaExtractor3);
            if (afbVar != null && closeable != null) {
                try {
                    afbVar.a.add(closeable);
                    if (afbVar.h) {
                        ((zeb) closeable).close();
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = mediaExtractor3;
                    if (mediaCodec4 != null) {
                    }
                    mediaExtractor.release();
                    if (closeable == null) {
                    }
                }
            }
            int i = 0;
            while (true) {
                try {
                    if (i >= mediaExtractor3.getTrackCount()) {
                        j3 = j6;
                        mediaFormat = null;
                        break;
                    }
                    mediaFormat = mediaExtractor3.getTrackFormat(i);
                    j3 = j6;
                    String string = mediaFormat.getString("mime");
                    if (string != null && string.startsWith("audio/")) {
                        mediaExtractor3.selectTrack(i);
                        break;
                    }
                    i++;
                    j6 = j3;
                } catch (Throwable th2) {
                    th = th2;
                    mediaExtractor = mediaExtractor3;
                    mediaCodec4 = null;
                }
            }
            if (mediaFormat == null) {
                mediaExtractor3.release();
                if (closeable != null) {
                    if (afbVar != null) {
                        afbVar.a.remove(closeable);
                    }
                    try {
                        ((zeb) closeable).close();
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
            if (max > 0) {
                mediaExtractor3.seekTo(max, 0);
            }
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            try {
                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                if (mediaFormat.containsKey("sample-rate")) {
                    try {
                        integer = mediaFormat.getInteger("sample-rate");
                    } catch (Throwable th3) {
                        th = th3;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = createDecoderByType;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                } else {
                    integer = 48000;
                }
                int integer2 = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 1;
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                float[] fArr = new float[480000];
                boolean z2 = false;
                int i2 = 0;
                boolean z3 = false;
                long j9 = -1;
                double d = 0.0d;
                while (!z2) {
                    try {
                        if (z3) {
                            j4 = j8;
                        } else {
                            j4 = j8;
                            try {
                                int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(5000L);
                                if (dequeueInputBuffer >= 0) {
                                    int readSampleData = mediaExtractor3.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                    try {
                                        if (readSampleData >= 0) {
                                            try {
                                                if (mediaExtractor3.getSampleTime() <= j4) {
                                                    mediaCodec2 = createDecoderByType;
                                                    try {
                                                        mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor3.getSampleTime(), 0);
                                                        mediaExtractor3.advance();
                                                        mediaCodec = mediaCodec2;
                                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                                        if (dequeueOutputBuffer == -2) {
                                                            try {
                                                                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                if (outputFormat.containsKey(str4)) {
                                                                    integer = outputFormat.getInteger(str4);
                                                                }
                                                                if (outputFormat.containsKey(str3)) {
                                                                    integer2 = outputFormat.getInteger(str3);
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                mediaCodec4 = mediaCodec;
                                                                mediaExtractor = mediaExtractor3;
                                                                if (mediaCodec4 != null) {
                                                                }
                                                                mediaExtractor.release();
                                                                if (closeable == null) {
                                                                }
                                                            }
                                                        } else if (dequeueOutputBuffer >= 0) {
                                                            if ((bufferInfo.flags & 4) != 0) {
                                                                z2 = true;
                                                            }
                                                            if (bufferInfo.size > 0) {
                                                                long j10 = bufferInfo.presentationTimeUs;
                                                                if (j10 + 100000 >= max) {
                                                                    if (j9 < 0) {
                                                                        jArr[0] = j10 / j3;
                                                                        j9 = j10;
                                                                    }
                                                                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                                                                    outputBuffer.position(bufferInfo.offset);
                                                                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                                    ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                                                    int remaining = asShortBuffer.remaining() / Math.max(1, integer2);
                                                                    str = str3;
                                                                    str2 = str4;
                                                                    double d2 = integer / 16000.0d;
                                                                    double d3 = remaining;
                                                                    int i3 = i2;
                                                                    int i4 = i3 + ((int) (d3 / d2)) + 2;
                                                                    j5 = max;
                                                                    if (i4 > 9680000) {
                                                                        z2 = true;
                                                                    }
                                                                    if (fArr.length < i4) {
                                                                        fArr = Arrays.copyOf(fArr, Math.max(i4, fArr.length << 1));
                                                                    }
                                                                    i2 = i3;
                                                                    double d4 = d;
                                                                    while (d4 < d3) {
                                                                        int i5 = (int) d4;
                                                                        d4 += d2;
                                                                        mediaExtractor = mediaExtractor3;
                                                                        try {
                                                                            int max2 = Math.max(i5 + 1, Math.min(remaining, (int) d4));
                                                                            float[] fArr2 = fArr;
                                                                            int i6 = i5;
                                                                            int i7 = 0;
                                                                            while (i6 < max2) {
                                                                                int i8 = max2;
                                                                                int i9 = 0;
                                                                                while (i9 < integer2) {
                                                                                    int i10 = i9;
                                                                                    i7 += asShortBuffer.get((i6 * integer2) + i10);
                                                                                    i9 = i10 + 1;
                                                                                }
                                                                                i6++;
                                                                                max2 = i8;
                                                                            }
                                                                            fArr2[i2] = (i7 / ((max2 - i5) * integer2)) / 32768.0f;
                                                                            i2++;
                                                                            fArr = fArr2;
                                                                            mediaExtractor3 = mediaExtractor;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            mediaCodec4 = mediaCodec;
                                                                            if (mediaCodec4 != null) {
                                                                                try {
                                                                                    mediaCodec4.stop();
                                                                                    mediaCodec4.release();
                                                                                } catch (Throwable unused2) {
                                                                                }
                                                                            }
                                                                            mediaExtractor.release();
                                                                            if (closeable == null) {
                                                                                throw th;
                                                                            }
                                                                            if (afbVar != null) {
                                                                                afbVar.a.remove(closeable);
                                                                            }
                                                                            try {
                                                                                ((zeb) closeable).close();
                                                                                throw th;
                                                                            } catch (Throwable unused3) {
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                    mediaExtractor2 = mediaExtractor3;
                                                                    fArr = fArr;
                                                                    d = d4 - d3;
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                    createDecoderByType = mediaCodec;
                                                                    str3 = str;
                                                                    str4 = str2;
                                                                    max = j5;
                                                                    mediaExtractor3 = mediaExtractor2;
                                                                    j8 = j4;
                                                                }
                                                            }
                                                            mediaExtractor2 = mediaExtractor3;
                                                            str = str3;
                                                            str2 = str4;
                                                            j5 = max;
                                                            i2 = i2;
                                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                            createDecoderByType = mediaCodec;
                                                            str3 = str;
                                                            str4 = str2;
                                                            max = j5;
                                                            mediaExtractor3 = mediaExtractor2;
                                                            j8 = j4;
                                                        }
                                                        mediaExtractor2 = mediaExtractor3;
                                                        str = str3;
                                                        str2 = str4;
                                                        j5 = max;
                                                        createDecoderByType = mediaCodec;
                                                        str3 = str;
                                                        str4 = str2;
                                                        max = j5;
                                                        mediaExtractor3 = mediaExtractor2;
                                                        j8 = j4;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        mediaExtractor = mediaExtractor3;
                                                        mediaCodec4 = mediaCodec2;
                                                        if (mediaCodec4 != null) {
                                                        }
                                                        mediaExtractor.release();
                                                        if (closeable == null) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                mediaCodec2 = createDecoderByType;
                                            }
                                        }
                                        mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        mediaCodec = mediaCodec3;
                                        z3 = true;
                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                        if (dequeueOutputBuffer == -2) {
                                        }
                                        mediaExtractor2 = mediaExtractor3;
                                        str = str3;
                                        str2 = str4;
                                        j5 = max;
                                        createDecoderByType = mediaCodec;
                                        str3 = str;
                                        str4 = str2;
                                        max = j5;
                                        mediaExtractor3 = mediaExtractor2;
                                        j8 = j4;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        mediaCodec = mediaCodec3;
                                        mediaCodec4 = mediaCodec;
                                        mediaExtractor = mediaExtractor3;
                                        if (mediaCodec4 != null) {
                                        }
                                        mediaExtractor.release();
                                        if (closeable == null) {
                                        }
                                    }
                                    mediaCodec3 = createDecoderByType;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                mediaCodec = createDecoderByType;
                            }
                        }
                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                        if (dequeueOutputBuffer == -2) {
                        }
                        mediaExtractor2 = mediaExtractor3;
                        str = str3;
                        str2 = str4;
                        j5 = max;
                        createDecoderByType = mediaCodec;
                        str3 = str;
                        str4 = str2;
                        max = j5;
                        mediaExtractor3 = mediaExtractor2;
                        j8 = j4;
                    } catch (Throwable th10) {
                        th = th10;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = mediaCodec;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                    mediaCodec = createDecoderByType;
                }
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
                int i11 = i2;
                float[] copyOf = i11 == 0 ? null : Arrays.copyOf(fArr, i11);
                try {
                    mediaCodec.stop();
                    mediaCodec.release();
                } catch (Throwable unused4) {
                }
                mediaExtractor.release();
                if (closeable != null) {
                    if (afbVar != null) {
                        afbVar.a.remove(closeable);
                    }
                    try {
                        ((zeb) closeable).close();
                    } catch (Throwable unused5) {
                    }
                }
                return copyOf;
            } catch (Throwable th11) {
                th = th11;
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
            }
        } catch (Throwable th12) {
            th = th12;
            mediaExtractor = mediaExtractor3;
            mediaCodec4 = null;
            closeable = null;
        }
    }

    public static long d(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int g(int i, int i2, float[] fArr) {
        int max = Math.max(0, i);
        int min = Math.min(fArr.length, i2);
        int max2 = Math.max(0, Math.min(fArr.length, (max + min) / 2));
        double d = Double.MAX_VALUE;
        while (true) {
            int i3 = max + 1600;
            if (i3 > min) {
                return max2;
            }
            double d2 = 0.0d;
            for (int i4 = max; i4 < i3; i4++) {
                float f = fArr[i4];
                d2 += f * f;
            }
            if (d2 < d) {
                max2 = max + 800;
                d = d2;
            }
            max += 800;
        }
    }

    public static float k(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void c() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        i();
        synchronized (this.a) {
            closeableArr = (Closeable[]) this.a.toArray(new Closeable[0]);
        }
        for (Closeable closeable : closeableArr) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean e(int i) {
        ueb uebVar = (ueb) this.i.get(Integer.valueOf(i));
        return (uebVar != null && uebVar.c) || ((long) i) * 30000 >= this.k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        int a;
        int a2;
        veb vebVar;
        if (!this.o || this.p || this.h || this.f == null) {
            return;
        }
        int a3 = a(this.l);
        long j = this.m;
        if (j <= this.l) {
            j = this.k;
            if (j == Long.MAX_VALUE) {
                a = ConnectionsManager.DEFAULT_DATACENTER_ID;
                web webVar = this.n;
                a2 = a(webVar == null ? webVar.get() : this.l);
                if (e(a2)) {
                    int i = -1;
                    if (this.d >= 0) {
                        for (int i2 = a2 + 1; i2 <= this.d + a2 && i < 0 && i2 * 30000 < this.k; i2++) {
                            if (!e(i2)) {
                                i = i2;
                            }
                        }
                    } else {
                        for (int max = Math.max(a3, a2); max <= a && i < 0 && max * 30000 < this.k; max++) {
                            if (!e(max)) {
                                i = max;
                            }
                        }
                        while (a3 < a2 && a3 <= a && i < 0) {
                            if (!e(a3)) {
                                i = a3;
                            }
                            a3++;
                        }
                    }
                    a2 = i;
                }
                if (a2 >= 0) {
                    if (this.r || (vebVar = this.t) == null) {
                        return;
                    }
                    this.r = true;
                    vebVar.a(this.s);
                    return;
                }
                this.p = true;
                final int i3 = this.g;
                final long j2 = a2 * 30000;
                final long j3 = 30000 + j2;
                Integer valueOf = Integer.valueOf(a2);
                HashMap hashMap = this.j;
                final Long l = (Long) hashMap.get(valueOf);
                final Long l2 = (Long) hashMap.get(Integer.valueOf(a2 + 1));
                final int i4 = a2;
                new Thread(new Runnable() { // from class: reb
                    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        float[] fArr;
                        long j4;
                        long j5;
                        long j6;
                        float[] fArr2;
                        char c;
                        long longValue;
                        long longValue2;
                        final afb afbVar = afb.this;
                        long j7 = j2;
                        long[] jArr = {j7};
                        long j8 = j7 - 2000;
                        long max2 = Math.max(0L, j7 - 3500);
                        long j9 = j3;
                        long j10 = j9 + 2000;
                        try {
                            fArr = afb.b(afbVar.c, max2, 3500 + j9, jArr, afbVar);
                        } catch (Throwable th) {
                            ef4.e("Dictation: captions: can't hear the video", th);
                            fArr = null;
                        }
                        final int i5 = i4;
                        if (fArr != null) {
                            long j11 = jArr[0];
                            long length = (fArr.length / 16) + j11;
                            r23 = length < j9 + 2500 ? length : Long.MAX_VALUE;
                            if (i5 == 0) {
                                longValue = j11;
                                c = 4;
                            } else {
                                c = 4;
                                Long l3 = l;
                                longValue = l3 != null ? l3.longValue() : (afb.g(((int) (j8 - j11)) << 4, ((int) ((j7 + 2000) - j11)) << 4, fArr) / 16) + j11;
                            }
                            if (r23 <= j10) {
                                longValue2 = r23;
                            } else {
                                Long l4 = l2;
                                longValue2 = l4 != null ? l4.longValue() : j11 + (afb.g(((int) ((j9 - 2000) - j11)) << 4, ((int) (j10 - j11)) << 4, fArr) / 16);
                            }
                            long max3 = Math.max(j11, Math.min(length, longValue));
                            long max4 = Math.max(max3, Math.min(length, longValue2));
                            int max5 = (int) Math.max(0L, Math.min(fArr.length, ((max3 - 1500) - j11) << c));
                            j4 = max2;
                            int max6 = (int) Math.max(max5, Math.min(fArr.length, ((max4 + 1500) - j11) << c));
                            j5 = j11 + (max5 / 16);
                            if (max4 - max3 >= 100) {
                                j9 = max4;
                                fArr2 = Arrays.copyOfRange(fArr, max5, max6);
                                j6 = max3;
                                if (fArr != null) {
                                    j4 = r23;
                                }
                                final int i6 = i3;
                                final long j12 = j5;
                                final float[] fArr3 = fArr2;
                                final long j13 = j6;
                                final long j14 = j9;
                                final long j15 = j4;
                                pl.e3(new Runnable() { // from class: seb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i7;
                                        long j16;
                                        veb vebVar2;
                                        afb afbVar2 = afb.this;
                                        int i8 = i6;
                                        long j17 = j15;
                                        int i9 = i5;
                                        final float[] fArr4 = fArr3;
                                        long j18 = j13;
                                        long j19 = j14;
                                        long j20 = j12;
                                        HashMap hashMap2 = afbVar2.j;
                                        if (afbVar2.h || i8 != afbVar2.g) {
                                            return;
                                        }
                                        if (j17 != Long.MAX_VALUE) {
                                            i7 = i9;
                                            j16 = j18;
                                            afbVar2.k = Math.min(afbVar2.k, Math.max(j17, 1L));
                                        } else {
                                            i7 = i9;
                                            j16 = j18;
                                        }
                                        ueb uebVar = new ueb();
                                        afbVar2.i.put(Integer.valueOf(i7), uebVar);
                                        if (fArr4 == null) {
                                            uebVar.c = true;
                                            afbVar2.p = false;
                                            if (i7 != 0 || afbVar2.k > 1 || afbVar2.q || (vebVar2 = afbVar2.t) == null) {
                                                afbVar2.f();
                                                return;
                                            } else {
                                                afbVar2.o = false;
                                                vebVar2.c();
                                                return;
                                            }
                                        }
                                        hashMap2.put(Integer.valueOf(i7), Long.valueOf(j16));
                                        if (j19 < afbVar2.k) {
                                            hashMap2.put(Integer.valueOf(i7 + 1), Long.valueOf(j19));
                                        }
                                        long j21 = i7 == 0 ? Long.MIN_VALUE : j16;
                                        if (j19 >= afbVar2.k) {
                                            j19 = Long.MAX_VALUE;
                                        }
                                        mo3 mo3Var = (mo3) afbVar2.f.b;
                                        if (afbVar2.t != null && afbVar2.x == null && !DictationAsr.F(mo3Var) && !DictationAsr.B(mo3Var)) {
                                            mza mzaVar = new mza((Object) afbVar2, (Object) mo3Var, (Object) new long[2], (byte) 19);
                                            afbVar2.x = mzaVar;
                                            DictationAsr.j(mzaVar);
                                        }
                                        mza mzaVar2 = afbVar2.x;
                                        final oo3 oo3Var = afbVar2.f;
                                        final teb tebVar = new teb(afbVar2, i8, uebVar, j20, j21, j19);
                                        mo3[] mo3VarArr = DictationAsr.a;
                                        final boolean[] zArr = {false};
                                        DictationAsr.x0((mo3) oo3Var.b, true, new no3() { // from class: go3
                                            @Override // no3
                                            public final void a(boolean z2) {
                                                boolean[] zArr2 = zArr;
                                                teb tebVar2 = tebVar;
                                                float[] fArr5 = fArr4;
                                                oo3 oo3Var2 = oo3Var;
                                                mo3[] mo3VarArr2 = DictationAsr.a;
                                                if (zArr2[0]) {
                                                    return;
                                                }
                                                if (z2) {
                                                    new Thread(new dp1(fArr5, oo3Var2, tebVar2, zArr2, (byte) 13), "DictationAsrFile").start();
                                                } else {
                                                    tebVar2.a(null, null, true);
                                                }
                                            }
                                        });
                                        afbVar2.w = new pn1(zArr, (byte) 1);
                                        if (mzaVar2 == null || mzaVar2 != afbVar2.x) {
                                            return;
                                        }
                                        mzaVar2.run();
                                    }
                                });
                            }
                            j9 = max4;
                            j6 = max3;
                        } else {
                            j4 = max2;
                            j5 = j7;
                            j6 = j5;
                        }
                        fArr2 = null;
                        if (fArr != null) {
                        }
                        final int i62 = i3;
                        final long j122 = j5;
                        final float[] fArr32 = fArr2;
                        final long j132 = j6;
                        final long j142 = j9;
                        final long j152 = j4;
                        pl.e3(new Runnable() { // from class: seb
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7;
                                long j16;
                                veb vebVar2;
                                afb afbVar2 = afb.this;
                                int i8 = i62;
                                long j17 = j152;
                                int i9 = i5;
                                final float[] fArr4 = fArr32;
                                long j18 = j132;
                                long j19 = j142;
                                long j20 = j122;
                                HashMap hashMap2 = afbVar2.j;
                                if (afbVar2.h || i8 != afbVar2.g) {
                                    return;
                                }
                                if (j17 != Long.MAX_VALUE) {
                                    i7 = i9;
                                    j16 = j18;
                                    afbVar2.k = Math.min(afbVar2.k, Math.max(j17, 1L));
                                } else {
                                    i7 = i9;
                                    j16 = j18;
                                }
                                ueb uebVar = new ueb();
                                afbVar2.i.put(Integer.valueOf(i7), uebVar);
                                if (fArr4 == null) {
                                    uebVar.c = true;
                                    afbVar2.p = false;
                                    if (i7 != 0 || afbVar2.k > 1 || afbVar2.q || (vebVar2 = afbVar2.t) == null) {
                                        afbVar2.f();
                                        return;
                                    } else {
                                        afbVar2.o = false;
                                        vebVar2.c();
                                        return;
                                    }
                                }
                                hashMap2.put(Integer.valueOf(i7), Long.valueOf(j16));
                                if (j19 < afbVar2.k) {
                                    hashMap2.put(Integer.valueOf(i7 + 1), Long.valueOf(j19));
                                }
                                long j21 = i7 == 0 ? Long.MIN_VALUE : j16;
                                if (j19 >= afbVar2.k) {
                                    j19 = Long.MAX_VALUE;
                                }
                                mo3 mo3Var = (mo3) afbVar2.f.b;
                                if (afbVar2.t != null && afbVar2.x == null && !DictationAsr.F(mo3Var) && !DictationAsr.B(mo3Var)) {
                                    mza mzaVar = new mza((Object) afbVar2, (Object) mo3Var, (Object) new long[2], (byte) 19);
                                    afbVar2.x = mzaVar;
                                    DictationAsr.j(mzaVar);
                                }
                                mza mzaVar2 = afbVar2.x;
                                final oo3 oo3Var = afbVar2.f;
                                final teb tebVar = new teb(afbVar2, i8, uebVar, j20, j21, j19);
                                mo3[] mo3VarArr = DictationAsr.a;
                                final boolean[] zArr = {false};
                                DictationAsr.x0((mo3) oo3Var.b, true, new no3() { // from class: go3
                                    @Override // no3
                                    public final void a(boolean z2) {
                                        boolean[] zArr2 = zArr;
                                        teb tebVar2 = tebVar;
                                        float[] fArr5 = fArr4;
                                        oo3 oo3Var2 = oo3Var;
                                        mo3[] mo3VarArr2 = DictationAsr.a;
                                        if (zArr2[0]) {
                                            return;
                                        }
                                        if (z2) {
                                            new Thread(new dp1(fArr5, oo3Var2, tebVar2, zArr2, (byte) 13), "DictationAsrFile").start();
                                        } else {
                                            tebVar2.a(null, null, true);
                                        }
                                    }
                                });
                                afbVar2.w = new pn1(zArr, (byte) 1);
                                if (mzaVar2 == null || mzaVar2 != afbVar2.x) {
                                    return;
                                }
                                mzaVar2.run();
                            }
                        });
                    }
                }, "StoryCaptions").start();
                return;
            }
        }
        a = a(j - 1);
        web webVar2 = this.n;
        a2 = a(webVar2 == null ? webVar2.get() : this.l);
        if (e(a2)) {
        }
        if (a2 >= 0) {
        }
    }

    public final void h(long j, long j2, veb vebVar) {
        this.t = vebVar;
        if (this.f != null) {
            this.l = j;
            this.m = j2;
            this.o = true;
            this.r = false;
            ArrayList arrayList = this.s;
            if (!arrayList.isEmpty()) {
                vebVar.a(arrayList);
            }
            f();
        }
    }

    public final void i() {
        this.g++;
        pn1 pn1Var = this.w;
        if (pn1Var != null) {
            pn1Var.run();
            this.w = null;
        }
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            if (!((ueb) it.next()).c) {
                it.remove();
            }
        }
        this.p = false;
        this.o = false;
        j();
        this.t = null;
    }

    public final void j() {
        mza mzaVar = this.x;
        if (mzaVar != null) {
            DictationAsr.e0(mzaVar);
            this.x = null;
            veb vebVar = this.t;
            if (vebVar != null) {
                vebVar.b(0L, 0L, false);
            }
        }
    }
}
