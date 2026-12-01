// default package

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u40 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final c10 b;
    public final yl6 c;
    public p40 d;
    public final x40 e;
    public final boolean f;
    public final int g;
    public final t40 h;
    public final ib6 i = new ib6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public u40(AudioTrack audioTrack, c10 c10Var, yl6 yl6Var, xlb xlbVar) {
        int i;
        this.a = audioTrack;
        this.b = c10Var;
        this.c = yl6Var;
        int i2 = c10Var.a;
        boolean N = jhc.N(i2);
        this.f = N;
        if (N) {
            i = jhc.u(i2) * Integer.bitCount(c10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new x40(new m25(this), xlbVar, audioTrack, c10Var.a, i, c10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && yl6Var != null) {
            this.d = new p40(audioTrack, yl6Var);
        }
        this.h = c() ? new t40(this) : null;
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
        x40 x40Var;
        xlb xlbVar;
        int i;
        AudioTrack audioTrack;
        long j2;
        boolean z;
        long b;
        long j3;
        long Z;
        byte b2;
        String str;
        long j4;
        boolean z2;
        k40 k40Var;
        k40 k40Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        k40 k40Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        x40 x40Var2 = this.e;
        xlb xlbVar2 = x40Var2.b;
        int i2 = x40Var2.e;
        l40 l40Var = x40Var2.h;
        AudioTrack audioTrack2 = x40Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = x40Var2.c;
            xlbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - x40Var2.l >= 30000) {
                long Z2 = jhc.Z(i2, x40Var2.a());
                if (Z2 != 0) {
                    jArr[x40Var2.s] = jhc.H(Z2, x40Var2.i) - nanoTime;
                    x40Var2.s = (x40Var2.s + 1) % 10;
                    int i3 = x40Var2.t;
                    if (i3 < 10) {
                        x40Var2.t = i3 + 1;
                    }
                    x40Var2.l = nanoTime;
                    x40Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = x40Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        x40Var2.k = (jArr[i4] / i5) + x40Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    x40Var = x40Var2;
                    xlbVar = xlbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = x40Var2.n;
            if (!x40Var2.g || (method = x40Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - x40Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = jhc.a;
                        try {
                            intValue = (num.intValue() * 1000) - x40Var2.f;
                            x40Var2.n = intValue;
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
                        x40Var2.n = max;
                        if (max > 10000000) {
                            ald.f(str, "Ignoring impossibly large audio latency: " + max);
                            x40Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        x40Var2.m = method2;
                        x40Var2.o = nanoTime;
                        if (j6 == x40Var2.n) {
                        }
                        float f = x40Var2.i;
                        long b6 = x40Var2.b(nanoTime);
                        k40Var = l40Var.a;
                        k40Var2 = l40Var.a;
                        xlbVar = xlbVar2;
                        int i6 = l40Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        l40Var.g = nanoTime;
                        AudioTrack audioTrack3 = k40Var.a;
                        AudioTimestamp audioTimestamp2 = k40Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        k40Var3 = k40Var2;
                        b3 = 4;
                        b4 = l40Var.d;
                        if (b4 == 0) {
                        }
                        xlbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (l40Var.d != 2) {
                        }
                        x40 x40Var3 = x40Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = jhc.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    x40Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == x40Var2.n;
            float f2 = x40Var2.i;
            long b62 = x40Var2.b(nanoTime);
            k40Var = l40Var.a;
            k40Var2 = l40Var.a;
            xlbVar = xlbVar2;
            int i62 = l40Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - l40Var.g >= l40Var.f) {
                l40Var.g = nanoTime;
                AudioTrack audioTrack32 = k40Var.a;
                AudioTimestamp audioTimestamp22 = k40Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = k40Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (k40Var.f) {
                            k40Var.g += j8;
                            k40Var.f = false;
                        } else {
                            k40Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    k40Var.d = j7;
                    k40Var.e = j7 + k40Var.g + (k40Var.c << 32);
                }
                if (z3) {
                    x40Var = x40Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    m25 m25Var = l40Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = jhc.Z(i62, k40Var2.e) + jhc.D(nanoTime - (k40Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = k40Var.e;
                        m25Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((u40) m25Var.a).b();
                        HashSet hashSet = kw6.a;
                        ald.f(str, str3);
                        l40Var.a(4);
                        x40Var = x40Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = k40Var.e;
                            m25Var.getClass();
                            x40Var = x40Var2;
                            k40Var3 = k40Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((u40) m25Var.a).b();
                            HashSet hashSet2 = kw6.a;
                            ald.f(str, str4);
                            b3 = 4;
                            l40Var.a(4);
                        } else {
                            x40Var = x40Var2;
                            k40Var3 = k40Var2;
                            b3 = 4;
                            if (l40Var.d == 4) {
                                l40Var.a(0);
                            }
                        }
                        b4 = l40Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= l40Var.e) {
                                    l40Var.h = k40Var.e;
                                    l40Var.i = j13 / 1000;
                                    l40Var.a(1);
                                }
                            } else if (nanoTime - l40Var.e > j4) {
                                l40Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        qmb.c();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    l40Var.a(0);
                                }
                            } else if (!z3) {
                                l40Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = k40Var.e;
                            long j15 = l40Var.h;
                            if (j14 > j15) {
                                k40 k40Var4 = k40Var3;
                                if (Math.abs((jhc.D(nanoTime - (k40Var4.b.nanoTime / 1000), f2) + jhc.Z(i62, k40Var4.e)) - (jhc.D(nanoTime - l40Var.i, f2) + jhc.Z(i62, j15))) < 1000) {
                                    l40Var.a(2);
                                }
                            }
                            if (nanoTime - l40Var.e > 2000000) {
                                l40Var.a(3);
                            } else {
                                l40Var.h = k40Var.e;
                                l40Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            l40Var.a(0);
                        }
                    }
                }
                k40Var3 = k40Var2;
                b3 = 4;
                b4 = l40Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                x40Var = x40Var2;
                i = i2;
            }
        } else {
            j = b5;
            x40Var = x40Var2;
            xlbVar = xlbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        xlbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = l40Var.d != 2;
        x40 x40Var32 = x40Var;
        if (z) {
            b = x40Var32.b(nanoTime22);
        } else {
            float f3 = x40Var32.i;
            k40 k40Var5 = l40Var.a;
            b = jhc.D(nanoTime22 - (k40Var5.b.nanoTime / j2), f3) + jhc.Z(l40Var.b, k40Var5.e);
        }
        j3 = b;
        Z = jhc.Z(i, j);
        if (j3 < Z) {
            x40Var32.e();
            l40Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = l40Var.d) != 0 && b2 != 1)) {
                x40Var32.d(j3);
            }
            long j16 = x40Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - x40Var32.y;
                long D = jhc.D(nanoTime22 - j16, x40Var32.i);
                long j18 = x40Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = jhc.j(j3, j18 - j19, j18 + j19);
                }
            }
            x40Var32.z = nanoTime22;
            x40Var32.y = j3;
        } else if (playState == 1) {
            x40Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = jhc.a;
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
            x40 x40Var = this.e;
            x40Var.A = true;
            x40Var.h.a.f = true;
        }
    }

    public final void f(wk8 wk8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = wk8Var.a();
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
        yl6 yl6Var;
        w40 w40Var;
        g00 g00Var;
        int i2;
        long j2 = j;
        c10 c10Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = pb3.k(c10Var.a, byteBuffer);
        }
        ib6 ib6Var = this.i;
        ib6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = ib6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > jhc.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                ib6Var.e(-1, new i00((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (c10Var.d) {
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
        if (z && (yl6Var = this.c) != null && (g00Var = (w40Var = (w40) yl6Var.b).h) != null) {
            d00 d00Var = d00.f;
            w40Var.g = d00Var;
            g00Var.n(d00Var);
        }
        throw new w00(write, z);
    }
}
