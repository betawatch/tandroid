// default package

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h60 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final n20 b;
    public final yhg c;
    public c60 d;
    public final k60 e;
    public final boolean f;
    public final int g;
    public final g60 h;
    public final m96 i = new m96(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public h60(AudioTrack audioTrack, n20 n20Var, yhg yhgVar, peb pebVar) {
        int i;
        this.a = audioTrack;
        this.b = n20Var;
        this.c = yhgVar;
        int i2 = n20Var.a;
        boolean P = ojf.P(i2);
        this.f = P;
        if (P) {
            i = ojf.w(i2) * Integer.bitCount(n20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new k60(new pk6(this, (byte) 6), pebVar, audioTrack, n20Var.a, i, n20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && yhgVar != null) {
            this.d = new c60(audioTrack, yhgVar);
        }
        this.h = c() ? new g60(this) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a() {
        long j;
        k60 k60Var;
        peb pebVar;
        int i;
        AudioTrack audioTrack;
        long j2;
        boolean z;
        long b;
        long j3;
        long e0;
        byte b2;
        String str;
        long j4;
        boolean z2;
        x50 x50Var;
        x50 x50Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        x50 x50Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        k60 k60Var2 = this.e;
        peb pebVar2 = k60Var2.b;
        int i2 = k60Var2.e;
        y50 y50Var = k60Var2.h;
        AudioTrack audioTrack2 = k60Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = k60Var2.c;
            pebVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - k60Var2.l >= 30000) {
                long e02 = ojf.e0(i2, k60Var2.a());
                if (e02 != 0) {
                    jArr[k60Var2.s] = ojf.J(e02, k60Var2.i) - nanoTime;
                    k60Var2.s = (k60Var2.s + 1) % 10;
                    int i3 = k60Var2.t;
                    if (i3 < 10) {
                        k60Var2.t = i3 + 1;
                    }
                    k60Var2.l = nanoTime;
                    k60Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = k60Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        k60Var2.k = (jArr[i4] / i5) + k60Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    k60Var = k60Var2;
                    pebVar = pebVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = k60Var2.n;
            if (!k60Var2.g || (method = k60Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - k60Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = ojf.a;
                        try {
                            intValue = (num.intValue() * 1000) - k60Var2.f;
                            k60Var2.n = intValue;
                            str = "AudioTrackAudioOutput";
                        } catch (Exception unused) {
                            str = "AudioTrackAudioOutput";
                        }
                    } catch (Exception unused2) {
                        str = "AudioTrackAudioOutput";
                        method2 = null;
                    }
                    try {
                        long max = Math.max(intValue, 0L);
                        k60Var2.n = max;
                        if (max > 10000000) {
                            dog.g(str, "Ignoring impossibly large audio latency: " + max);
                            k60Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        k60Var2.m = method2;
                        k60Var2.o = nanoTime;
                        if (j6 == k60Var2.n) {
                        }
                        float f = k60Var2.i;
                        long b6 = k60Var2.b(nanoTime);
                        x50Var = y50Var.a;
                        x50Var2 = y50Var.a;
                        pebVar = pebVar2;
                        int i6 = y50Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        y50Var.g = nanoTime;
                        AudioTrack audioTrack3 = x50Var.a;
                        AudioTimestamp audioTimestamp2 = x50Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        x50Var3 = x50Var2;
                        b3 = 4;
                        b4 = y50Var.d;
                        if (b4 == 0) {
                        }
                        pebVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (y50Var.d != 2) {
                        }
                        k60 k60Var3 = k60Var;
                        if (z) {
                        }
                        j3 = b;
                        e0 = ojf.e0(i, j);
                        if (j3 < e0) {
                        }
                    }
                    k60Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == k60Var2.n;
            float f2 = k60Var2.i;
            long b62 = k60Var2.b(nanoTime);
            x50Var = y50Var.a;
            x50Var2 = y50Var.a;
            pebVar = pebVar2;
            int i62 = y50Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - y50Var.g >= y50Var.f) {
                y50Var.g = nanoTime;
                AudioTrack audioTrack32 = x50Var.a;
                AudioTimestamp audioTimestamp22 = x50Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = x50Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (x50Var.f) {
                            x50Var.g += j8;
                            x50Var.f = false;
                        } else {
                            x50Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    x50Var.d = j7;
                    x50Var.e = j7 + x50Var.g + (x50Var.c << 32);
                }
                if (z3) {
                    k60Var = k60Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    pk6 pk6Var = y50Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long e03 = ojf.e0(i62, x50Var2.e) + ojf.F(nanoTime - (x50Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = x50Var.e;
                        pk6Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((h60) pk6Var.b).b();
                        HashSet hashSet = qu6.a;
                        dog.g(str, str3);
                        y50Var.a(4);
                        k60Var = k60Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(e03 - j11) > 5000000) {
                            long j12 = x50Var.e;
                            pk6Var.getClass();
                            k60Var = k60Var2;
                            x50Var3 = x50Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((h60) pk6Var.b).b();
                            HashSet hashSet2 = qu6.a;
                            dog.g(str, str4);
                            b3 = 4;
                            y50Var.a(4);
                        } else {
                            k60Var = k60Var2;
                            x50Var3 = x50Var2;
                            b3 = 4;
                            if (y50Var.d == 4) {
                                y50Var.a(0);
                            }
                        }
                        b4 = y50Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= y50Var.e) {
                                    y50Var.h = x50Var.e;
                                    y50Var.i = j13 / 1000;
                                    y50Var.a(1);
                                }
                            } else if (nanoTime - y50Var.e > j4) {
                                y50Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        fce.a();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    y50Var.a(0);
                                }
                            } else if (!z3) {
                                y50Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = x50Var.e;
                            long j15 = y50Var.h;
                            if (j14 > j15) {
                                x50 x50Var4 = x50Var3;
                                if (Math.abs((ojf.F(nanoTime - (x50Var4.b.nanoTime / 1000), f2) + ojf.e0(i62, x50Var4.e)) - (ojf.F(nanoTime - y50Var.i, f2) + ojf.e0(i62, j15))) < 1000) {
                                    y50Var.a(2);
                                }
                            }
                            if (nanoTime - y50Var.e > 2000000) {
                                y50Var.a(3);
                            } else {
                                y50Var.h = x50Var.e;
                                y50Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            y50Var.a(0);
                        }
                    }
                }
                x50Var3 = x50Var2;
                b3 = 4;
                b4 = y50Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                k60Var = k60Var2;
                i = i2;
            }
        } else {
            j = b5;
            k60Var = k60Var2;
            pebVar = pebVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        pebVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = y50Var.d != 2;
        k60 k60Var32 = k60Var;
        if (z) {
            b = k60Var32.b(nanoTime22);
        } else {
            float f3 = k60Var32.i;
            x50 x50Var5 = y50Var.a;
            b = ojf.F(nanoTime22 - (x50Var5.b.nanoTime / j2), f3) + ojf.e0(y50Var.b, x50Var5.e);
        }
        j3 = b;
        e0 = ojf.e0(i, j);
        if (j3 < e0) {
            k60Var32.e();
            y50Var.a(0);
            return e0;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = y50Var.d) != 0 && b2 != 1)) {
                k60Var32.d(j3);
            }
            long j16 = k60Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - k60Var32.y;
                long F = ojf.F(nanoTime22 - j16, k60Var32.i);
                long j18 = k60Var32.y + F;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (F * 10) / 100;
                    j3 = ojf.k(j3, j18 - j19, j18 + j19);
                }
            }
            k60Var32.z = nanoTime22;
            k60Var32.y = j3;
        } else if (playState == 1) {
            k60Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = ojf.a;
        return ((j + j2) - 1) / j2;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback();
    }

    public final void d(int i, int i2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.a.setOffloadDelayPadding(i, i2);
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 29) {
            AudioTrack audioTrack = this.a;
            if (audioTrack.getPlayState() != 3) {
                return;
            }
            audioTrack.setOffloadEndOfStream();
            k60 k60Var = this.e;
            k60Var.A = true;
            k60Var.h.a.f = true;
        }
    }

    public final void f(yi8 yi8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = yi8Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (a.equals(logSessionId)) {
                return;
            }
            this.a.setLogSessionId(a);
        }
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        AudioTrack audioTrack;
        int write;
        boolean z;
        yhg yhgVar;
        j60 j60Var;
        n10 n10Var;
        int i2;
        long j2 = j;
        n20 n20Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = y93.k(n20Var.a, byteBuffer);
        }
        m96 m96Var = this.i;
        m96Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = m96Var.b;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > ojf.s(audioTrack.getSampleRate(), a());
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                m96Var.e(-1, new ez((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (n20Var.d) {
            if (j2 == Long.MIN_VALUE) {
                j2 = this.m;
            } else {
                this.m = j2;
            }
            int remaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining2, 1, j2 * 1000);
            } else {
                AudioTrack audioTrack3 = audioTrack;
                if (this.n == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.n = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.n.putInt(1431633921);
                }
                if (this.o == 0) {
                    this.n.putInt(4, remaining2);
                    this.n.putLong(8, j2 * 1000);
                    this.n.position(0);
                    this.o = remaining2;
                }
                int remaining3 = this.n.remaining();
                if (remaining3 > 0) {
                    int write2 = audioTrack3.write(this.n, remaining3, 1);
                    if (write2 < 0) {
                        this.o = 0;
                        write = write2;
                    } else if (write2 < remaining3) {
                        write = 0;
                    }
                }
                write = audioTrack3.write(byteBuffer, remaining2, 1);
                if (write < 0) {
                    this.o = 0;
                } else {
                    this.o -= write;
                }
            }
        } else {
            write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (write >= 0) {
            z = write == remaining;
            if (z2) {
                this.k += write;
                return z;
            }
            if (z) {
                this.l = (this.p * i) + this.l;
            }
            return z;
        }
        z = (Build.VERSION.SDK_INT >= 24 && write == -6) || write == -32;
        if (z && (yhgVar = this.c) != null && (n10Var = (j60Var = (j60) yhgVar.b).h) != null) {
            k10 k10Var = k10.f;
            j60Var.g = k10Var;
            n10Var.p(k10Var);
        }
        throw new h20(write, z);
    }
}
