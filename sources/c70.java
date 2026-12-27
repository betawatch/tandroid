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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c70 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final i30 b;
    public final xv6 c;
    public x60 d;
    public final f70 e;
    public final boolean f;
    public final int g;
    public final b70 h;
    public final el6 i = new el6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public c70(AudioTrack audioTrack, i30 i30Var, xv6 xv6Var, y0c y0cVar) {
        int i;
        this.a = audioTrack;
        this.b = i30Var;
        this.c = xv6Var;
        int i2 = i30Var.a;
        boolean P = ghe.P(i2);
        this.f = P;
        if (P) {
            i = ghe.w(i2) * Integer.bitCount(i30Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new f70(new kb5(this), y0cVar, audioTrack, i30Var.a, i, i30Var.f);
        if (Build.VERSION.SDK_INT >= 24 && xv6Var != null) {
            this.d = new x60(audioTrack, xv6Var);
        }
        this.h = c() ? new b70(this) : null;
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
        f70 f70Var;
        y0c y0cVar;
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
        s60 s60Var;
        s60 s60Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        s60 s60Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        f70 f70Var2 = this.e;
        y0c y0cVar2 = f70Var2.b;
        int i2 = f70Var2.e;
        t60 t60Var = f70Var2.h;
        AudioTrack audioTrack2 = f70Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = f70Var2.c;
            y0cVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - f70Var2.l >= 30000) {
                long e02 = ghe.e0(i2, f70Var2.a());
                if (e02 != 0) {
                    jArr[f70Var2.s] = ghe.J(e02, f70Var2.i) - nanoTime;
                    f70Var2.s = (f70Var2.s + 1) % 10;
                    int i3 = f70Var2.t;
                    if (i3 < 10) {
                        f70Var2.t = i3 + 1;
                    }
                    f70Var2.l = nanoTime;
                    f70Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = f70Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        f70Var2.k = (jArr[i4] / i5) + f70Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    f70Var = f70Var2;
                    y0cVar = y0cVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = f70Var2.n;
            if (!f70Var2.g || (method = f70Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - f70Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = ghe.a;
                        try {
                            intValue = (num.intValue() * 1000) - f70Var2.f;
                            f70Var2.n = intValue;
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
                        f70Var2.n = max;
                        if (max > 10000000) {
                            rmf.g(str, "Ignoring impossibly large audio latency: " + max);
                            f70Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        f70Var2.m = method2;
                        f70Var2.o = nanoTime;
                        if (j6 == f70Var2.n) {
                        }
                        float f = f70Var2.i;
                        long b6 = f70Var2.b(nanoTime);
                        s60Var = t60Var.a;
                        s60Var2 = t60Var.a;
                        y0cVar = y0cVar2;
                        int i6 = t60Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        t60Var.g = nanoTime;
                        AudioTrack audioTrack3 = s60Var.a;
                        AudioTimestamp audioTimestamp2 = s60Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        s60Var3 = s60Var2;
                        b3 = 4;
                        b4 = t60Var.d;
                        if (b4 == 0) {
                        }
                        y0cVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (t60Var.d != 2) {
                        }
                        f70 f70Var3 = f70Var;
                        if (z) {
                        }
                        j3 = b;
                        e0 = ghe.e0(i, j);
                        if (j3 < e0) {
                        }
                    }
                    f70Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == f70Var2.n;
            float f2 = f70Var2.i;
            long b62 = f70Var2.b(nanoTime);
            s60Var = t60Var.a;
            s60Var2 = t60Var.a;
            y0cVar = y0cVar2;
            int i62 = t60Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - t60Var.g >= t60Var.f) {
                t60Var.g = nanoTime;
                AudioTrack audioTrack32 = s60Var.a;
                AudioTimestamp audioTimestamp22 = s60Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = s60Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (s60Var.f) {
                            s60Var.g += j8;
                            s60Var.f = false;
                        } else {
                            s60Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    s60Var.d = j7;
                    s60Var.e = j7 + s60Var.g + (s60Var.c << 32);
                }
                if (z3) {
                    f70Var = f70Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    kb5 kb5Var = t60Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long e03 = ghe.e0(i62, s60Var2.e) + ghe.F(nanoTime - (s60Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = s60Var.e;
                        kb5Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((c70) kb5Var.a).b();
                        HashSet hashSet = m67.a;
                        rmf.g(str, str3);
                        t60Var.a(4);
                        f70Var = f70Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(e03 - j11) > 5000000) {
                            long j12 = s60Var.e;
                            kb5Var.getClass();
                            f70Var = f70Var2;
                            s60Var3 = s60Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((c70) kb5Var.a).b();
                            HashSet hashSet2 = m67.a;
                            rmf.g(str, str4);
                            b3 = 4;
                            t60Var.a(4);
                        } else {
                            f70Var = f70Var2;
                            s60Var3 = s60Var2;
                            b3 = 4;
                            if (t60Var.d == 4) {
                                t60Var.a(0);
                            }
                        }
                        b4 = t60Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= t60Var.e) {
                                    t60Var.h = s60Var.e;
                                    t60Var.i = j13 / 1000;
                                    t60Var.a(1);
                                }
                            } else if (nanoTime - t60Var.e > j4) {
                                t60Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        dld.a();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    t60Var.a(0);
                                }
                            } else if (!z3) {
                                t60Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = s60Var.e;
                            long j15 = t60Var.h;
                            if (j14 > j15) {
                                s60 s60Var4 = s60Var3;
                                if (Math.abs((ghe.F(nanoTime - (s60Var4.b.nanoTime / 1000), f2) + ghe.e0(i62, s60Var4.e)) - (ghe.F(nanoTime - t60Var.i, f2) + ghe.e0(i62, j15))) < 1000) {
                                    t60Var.a(2);
                                }
                            }
                            if (nanoTime - t60Var.e > 2000000) {
                                t60Var.a(3);
                            } else {
                                t60Var.h = s60Var.e;
                                t60Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            t60Var.a(0);
                        }
                    }
                }
                s60Var3 = s60Var2;
                b3 = 4;
                b4 = t60Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                f70Var = f70Var2;
                i = i2;
            }
        } else {
            j = b5;
            f70Var = f70Var2;
            y0cVar = y0cVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        y0cVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = t60Var.d != 2;
        f70 f70Var32 = f70Var;
        if (z) {
            b = f70Var32.b(nanoTime22);
        } else {
            float f3 = f70Var32.i;
            s60 s60Var5 = t60Var.a;
            b = ghe.F(nanoTime22 - (s60Var5.b.nanoTime / j2), f3) + ghe.e0(t60Var.b, s60Var5.e);
        }
        j3 = b;
        e0 = ghe.e0(i, j);
        if (j3 < e0) {
            f70Var32.e();
            t60Var.a(0);
            return e0;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = t60Var.d) != 0 && b2 != 1)) {
                f70Var32.d(j3);
            }
            long j16 = f70Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - f70Var32.y;
                long F = ghe.F(nanoTime22 - j16, f70Var32.i);
                long j18 = f70Var32.y + F;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (F * 10) / 100;
                    j3 = ghe.k(j3, j18 - j19, j18 + j19);
                }
            }
            f70Var32.z = nanoTime22;
            f70Var32.y = j3;
        } else if (playState == 1) {
            f70Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = ghe.a;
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
            f70 f70Var = this.e;
            f70Var.A = true;
            f70Var.h.a.f = true;
        }
    }

    public final void f(ex8 ex8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = ex8Var.a();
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
        xv6 xv6Var;
        e70 e70Var;
        i20 i20Var;
        int i2;
        long j2 = j;
        i30 i30Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = of3.k(i30Var.a, byteBuffer);
        }
        el6 el6Var = this.i;
        el6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = el6Var.b;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > ghe.s(audioTrack.getSampleRate(), a());
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                el6Var.e(-1, new yz((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (i30Var.d) {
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
        if (z && (xv6Var = this.c) != null && (i20Var = (e70Var = (e70) xv6Var.a).h) != null) {
            f20 f20Var = f20.f;
            e70Var.g = f20Var;
            i20Var.p(f20Var);
        }
        throw new c30(write, z);
    }
}
