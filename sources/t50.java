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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final z10 b;
    public final ui9 c;
    public o50 d;
    public final w50 e;
    public final boolean f;
    public final int g;
    public final s50 h;
    public final se6 i = new se6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public t50(AudioTrack audioTrack, z10 z10Var, ui9 ui9Var, pqb pqbVar) {
        int i;
        this.a = audioTrack;
        this.b = z10Var;
        this.c = ui9Var;
        int i2 = z10Var.a;
        boolean N = gmc.N(i2);
        this.f = N;
        if (N) {
            i = gmc.u(i2) * Integer.bitCount(z10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new w50(new pv2(this), pqbVar, audioTrack, z10Var.a, i, z10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && ui9Var != null) {
            this.d = new o50(audioTrack, ui9Var);
        }
        this.h = c() ? new s50(this) : null;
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
        w50 w50Var;
        pqb pqbVar;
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
        j50 j50Var;
        j50 j50Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        j50 j50Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        w50 w50Var2 = this.e;
        pqb pqbVar2 = w50Var2.b;
        int i2 = w50Var2.e;
        k50 k50Var = w50Var2.h;
        AudioTrack audioTrack2 = w50Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = w50Var2.c;
            pqbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - w50Var2.l >= 30000) {
                long Z2 = gmc.Z(i2, w50Var2.a());
                if (Z2 != 0) {
                    jArr[w50Var2.s] = gmc.H(Z2, w50Var2.i) - nanoTime;
                    w50Var2.s = (w50Var2.s + 1) % 10;
                    int i3 = w50Var2.t;
                    if (i3 < 10) {
                        w50Var2.t = i3 + 1;
                    }
                    w50Var2.l = nanoTime;
                    w50Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = w50Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        w50Var2.k = (jArr[i4] / i5) + w50Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    w50Var = w50Var2;
                    pqbVar = pqbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = w50Var2.n;
            if (!w50Var2.g || (method = w50Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - w50Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = gmc.a;
                        try {
                            intValue = (num.intValue() * 1000) - w50Var2.f;
                            w50Var2.n = intValue;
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
                        w50Var2.n = max;
                        if (max > 10000000) {
                            zpd.f(str, "Ignoring impossibly large audio latency: " + max);
                            w50Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        w50Var2.m = method2;
                        w50Var2.o = nanoTime;
                        if (j6 == w50Var2.n) {
                        }
                        float f = w50Var2.i;
                        long b6 = w50Var2.b(nanoTime);
                        j50Var = k50Var.a;
                        j50Var2 = k50Var.a;
                        pqbVar = pqbVar2;
                        int i6 = k50Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        k50Var.g = nanoTime;
                        AudioTrack audioTrack3 = j50Var.a;
                        AudioTimestamp audioTimestamp2 = j50Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        j50Var3 = j50Var2;
                        b3 = 4;
                        b4 = k50Var.d;
                        if (b4 == 0) {
                        }
                        pqbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (k50Var.d != 2) {
                        }
                        w50 w50Var3 = w50Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = gmc.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    w50Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == w50Var2.n;
            float f2 = w50Var2.i;
            long b62 = w50Var2.b(nanoTime);
            j50Var = k50Var.a;
            j50Var2 = k50Var.a;
            pqbVar = pqbVar2;
            int i62 = k50Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - k50Var.g >= k50Var.f) {
                k50Var.g = nanoTime;
                AudioTrack audioTrack32 = j50Var.a;
                AudioTimestamp audioTimestamp22 = j50Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = j50Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (j50Var.f) {
                            j50Var.g += j8;
                            j50Var.f = false;
                        } else {
                            j50Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    j50Var.d = j7;
                    j50Var.e = j7 + j50Var.g + (j50Var.c << 32);
                }
                if (z3) {
                    w50Var = w50Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    pv2 pv2Var = k50Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = gmc.Z(i62, j50Var2.e) + gmc.D(nanoTime - (j50Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = j50Var.e;
                        pv2Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((t50) pv2Var.a).b();
                        HashSet hashSet = iz6.a;
                        zpd.f(str, str3);
                        k50Var.a(4);
                        w50Var = w50Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = j50Var.e;
                            pv2Var.getClass();
                            w50Var = w50Var2;
                            j50Var3 = j50Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((t50) pv2Var.a).b();
                            HashSet hashSet2 = iz6.a;
                            zpd.f(str, str4);
                            b3 = 4;
                            k50Var.a(4);
                        } else {
                            w50Var = w50Var2;
                            j50Var3 = j50Var2;
                            b3 = 4;
                            if (k50Var.d == 4) {
                                k50Var.a(0);
                            }
                        }
                        b4 = k50Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= k50Var.e) {
                                    k50Var.h = j50Var.e;
                                    k50Var.i = j13 / 1000;
                                    k50Var.a(1);
                                }
                            } else if (nanoTime - k50Var.e > j4) {
                                k50Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        irb.a();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    k50Var.a(0);
                                }
                            } else if (!z3) {
                                k50Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = j50Var.e;
                            long j15 = k50Var.h;
                            if (j14 > j15) {
                                j50 j50Var4 = j50Var3;
                                if (Math.abs((gmc.D(nanoTime - (j50Var4.b.nanoTime / 1000), f2) + gmc.Z(i62, j50Var4.e)) - (gmc.D(nanoTime - k50Var.i, f2) + gmc.Z(i62, j15))) < 1000) {
                                    k50Var.a(2);
                                }
                            }
                            if (nanoTime - k50Var.e > 2000000) {
                                k50Var.a(3);
                            } else {
                                k50Var.h = j50Var.e;
                                k50Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            k50Var.a(0);
                        }
                    }
                }
                j50Var3 = j50Var2;
                b3 = 4;
                b4 = k50Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                w50Var = w50Var2;
                i = i2;
            }
        } else {
            j = b5;
            w50Var = w50Var2;
            pqbVar = pqbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        pqbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = k50Var.d != 2;
        w50 w50Var32 = w50Var;
        if (z) {
            b = w50Var32.b(nanoTime22);
        } else {
            float f3 = w50Var32.i;
            j50 j50Var5 = k50Var.a;
            b = gmc.D(nanoTime22 - (j50Var5.b.nanoTime / j2), f3) + gmc.Z(k50Var.b, j50Var5.e);
        }
        j3 = b;
        Z = gmc.Z(i, j);
        if (j3 < Z) {
            w50Var32.e();
            k50Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = k50Var.d) != 0 && b2 != 1)) {
                w50Var32.d(j3);
            }
            long j16 = w50Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - w50Var32.y;
                long D = gmc.D(nanoTime22 - j16, w50Var32.i);
                long j18 = w50Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = gmc.j(j3, j18 - j19, j18 + j19);
                }
            }
            w50Var32.z = nanoTime22;
            w50Var32.y = j3;
        } else if (playState == 1) {
            w50Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = gmc.a;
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
            w50 w50Var = this.e;
            w50Var.A = true;
            w50Var.h.a.f = true;
        }
    }

    public final void f(zo8 zo8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = zo8Var.a();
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
        ui9 ui9Var;
        v50 v50Var;
        e10 e10Var;
        int i2;
        long j2 = j;
        z10 z10Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = ed3.k(z10Var.a, byteBuffer);
        }
        se6 se6Var = this.i;
        se6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = se6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > gmc.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                se6Var.e(-1, new g10((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (z10Var.d) {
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
        if (z && (ui9Var = this.c) != null && (e10Var = (v50Var = (v50) ui9Var.a).h) != null) {
            b10 b10Var = b10.f;
            v50Var.g = b10Var;
            e10Var.n(b10Var);
        }
        throw new t10(write, z);
    }
}
