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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final p10 b;
    public final hf9 c;
    public c50 d;
    public final k50 e;
    public final boolean f;
    public final int g;
    public final g50 h;
    public final bc6 i = new bc6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public h50(AudioTrack audioTrack, p10 p10Var, hf9 hf9Var, qmb qmbVar) {
        int i;
        this.a = audioTrack;
        this.b = p10Var;
        this.c = hf9Var;
        int i2 = p10Var.a;
        boolean N = gic.N(i2);
        this.f = N;
        if (N) {
            i = gic.u(i2) * Integer.bitCount(p10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new k50(new uu2(this), qmbVar, audioTrack, p10Var.a, i, p10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && hf9Var != null) {
            this.d = new c50(audioTrack, hf9Var);
        }
        this.h = c() ? new g50(this) : null;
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
        k50 k50Var;
        qmb qmbVar;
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
        x40 x40Var;
        x40 x40Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        x40 x40Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        k50 k50Var2 = this.e;
        qmb qmbVar2 = k50Var2.b;
        int i2 = k50Var2.e;
        y40 y40Var = k50Var2.h;
        AudioTrack audioTrack2 = k50Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = k50Var2.c;
            qmbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - k50Var2.l >= 30000) {
                long Z2 = gic.Z(i2, k50Var2.a());
                if (Z2 != 0) {
                    jArr[k50Var2.s] = gic.H(Z2, k50Var2.i) - nanoTime;
                    k50Var2.s = (k50Var2.s + 1) % 10;
                    int i3 = k50Var2.t;
                    if (i3 < 10) {
                        k50Var2.t = i3 + 1;
                    }
                    k50Var2.l = nanoTime;
                    k50Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = k50Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        k50Var2.k = (jArr[i4] / i5) + k50Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    k50Var = k50Var2;
                    qmbVar = qmbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = k50Var2.n;
            if (!k50Var2.g || (method = k50Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - k50Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = gic.a;
                        try {
                            intValue = (num.intValue() * 1000) - k50Var2.f;
                            k50Var2.n = intValue;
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
                        k50Var2.n = max;
                        if (max > 10000000) {
                            amd.f(str, "Ignoring impossibly large audio latency: " + max);
                            k50Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        k50Var2.m = method2;
                        k50Var2.o = nanoTime;
                        if (j6 == k50Var2.n) {
                        }
                        float f = k50Var2.i;
                        long b6 = k50Var2.b(nanoTime);
                        x40Var = y40Var.a;
                        x40Var2 = y40Var.a;
                        qmbVar = qmbVar2;
                        int i6 = y40Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        y40Var.g = nanoTime;
                        AudioTrack audioTrack3 = x40Var.a;
                        AudioTimestamp audioTimestamp2 = x40Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        x40Var3 = x40Var2;
                        b3 = 4;
                        b4 = y40Var.d;
                        if (b4 == 0) {
                        }
                        qmbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (y40Var.d != 2) {
                        }
                        k50 k50Var3 = k50Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = gic.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    k50Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == k50Var2.n;
            float f2 = k50Var2.i;
            long b62 = k50Var2.b(nanoTime);
            x40Var = y40Var.a;
            x40Var2 = y40Var.a;
            qmbVar = qmbVar2;
            int i62 = y40Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - y40Var.g >= y40Var.f) {
                y40Var.g = nanoTime;
                AudioTrack audioTrack32 = x40Var.a;
                AudioTimestamp audioTimestamp22 = x40Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = x40Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (x40Var.f) {
                            x40Var.g += j8;
                            x40Var.f = false;
                        } else {
                            x40Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    x40Var.d = j7;
                    x40Var.e = j7 + x40Var.g + (x40Var.c << 32);
                }
                if (z3) {
                    k50Var = k50Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    uu2 uu2Var = y40Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = gic.Z(i62, x40Var2.e) + gic.D(nanoTime - (x40Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = x40Var.e;
                        uu2Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((h50) uu2Var.a).b();
                        HashSet hashSet = cx6.a;
                        amd.f(str, str3);
                        y40Var.a(4);
                        k50Var = k50Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = x40Var.e;
                            uu2Var.getClass();
                            k50Var = k50Var2;
                            x40Var3 = x40Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((h50) uu2Var.a).b();
                            HashSet hashSet2 = cx6.a;
                            amd.f(str, str4);
                            b3 = 4;
                            y40Var.a(4);
                        } else {
                            k50Var = k50Var2;
                            x40Var3 = x40Var2;
                            b3 = 4;
                            if (y40Var.d == 4) {
                                y40Var.a(0);
                            }
                        }
                        b4 = y40Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= y40Var.e) {
                                    y40Var.h = x40Var.e;
                                    y40Var.i = j13 / 1000;
                                    y40Var.a(1);
                                }
                            } else if (nanoTime - y40Var.e > j4) {
                                y40Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        jnb.c();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    y40Var.a(0);
                                }
                            } else if (!z3) {
                                y40Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = x40Var.e;
                            long j15 = y40Var.h;
                            if (j14 > j15) {
                                x40 x40Var4 = x40Var3;
                                if (Math.abs((gic.D(nanoTime - (x40Var4.b.nanoTime / 1000), f2) + gic.Z(i62, x40Var4.e)) - (gic.D(nanoTime - y40Var.i, f2) + gic.Z(i62, j15))) < 1000) {
                                    y40Var.a(2);
                                }
                            }
                            if (nanoTime - y40Var.e > 2000000) {
                                y40Var.a(3);
                            } else {
                                y40Var.h = x40Var.e;
                                y40Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            y40Var.a(0);
                        }
                    }
                }
                x40Var3 = x40Var2;
                b3 = 4;
                b4 = y40Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                k50Var = k50Var2;
                i = i2;
            }
        } else {
            j = b5;
            k50Var = k50Var2;
            qmbVar = qmbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        qmbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = y40Var.d != 2;
        k50 k50Var32 = k50Var;
        if (z) {
            b = k50Var32.b(nanoTime22);
        } else {
            float f3 = k50Var32.i;
            x40 x40Var5 = y40Var.a;
            b = gic.D(nanoTime22 - (x40Var5.b.nanoTime / j2), f3) + gic.Z(y40Var.b, x40Var5.e);
        }
        j3 = b;
        Z = gic.Z(i, j);
        if (j3 < Z) {
            k50Var32.e();
            y40Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = y40Var.d) != 0 && b2 != 1)) {
                k50Var32.d(j3);
            }
            long j16 = k50Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - k50Var32.y;
                long D = gic.D(nanoTime22 - j16, k50Var32.i);
                long j18 = k50Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = gic.j(j3, j18 - j19, j18 + j19);
                }
            }
            k50Var32.z = nanoTime22;
            k50Var32.y = j3;
        } else if (playState == 1) {
            k50Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = gic.a;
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
            k50 k50Var = this.e;
            k50Var.A = true;
            k50Var.h.a.f = true;
        }
    }

    public final void f(nl8 nl8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = nl8Var.a();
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
        hf9 hf9Var;
        j50 j50Var;
        t00 t00Var;
        int i2;
        long j2 = j;
        p10 p10Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = ic3.k(p10Var.a, byteBuffer);
        }
        bc6 bc6Var = this.i;
        bc6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = bc6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > gic.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                bc6Var.e(-1, new v00((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (p10Var.d) {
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
        if (z && (hf9Var = this.c) != null && (t00Var = (j50Var = (j50) hf9Var.b).h) != null) {
            q00 q00Var = q00.f;
            j50Var.g = q00Var;
            t00Var.n(q00Var);
        }
        throw new j10(write, z);
    }
}
