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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final v10 b;
    public final in6 c;
    public i50 d;
    public final q50 e;
    public final boolean f;
    public final int g;
    public final m50 h;
    public final sc6 i = new sc6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public n50(AudioTrack audioTrack, v10 v10Var, in6 in6Var, mob mobVar) {
        int i;
        this.a = audioTrack;
        this.b = v10Var;
        this.c = in6Var;
        int i2 = v10Var.a;
        boolean N = dkc.N(i2);
        this.f = N;
        if (N) {
            i = dkc.u(i2) * Integer.bitCount(v10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new q50(new v35(this, (byte) 7), mobVar, audioTrack, v10Var.a, i, v10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && in6Var != null) {
            this.d = new i50(audioTrack, in6Var);
        }
        this.h = c() ? new m50(this) : null;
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
        q50 q50Var;
        mob mobVar;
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
        d50 d50Var;
        d50 d50Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        d50 d50Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        q50 q50Var2 = this.e;
        mob mobVar2 = q50Var2.b;
        int i2 = q50Var2.e;
        e50 e50Var = q50Var2.h;
        AudioTrack audioTrack2 = q50Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = q50Var2.c;
            mobVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - q50Var2.l >= 30000) {
                long Z2 = dkc.Z(i2, q50Var2.a());
                if (Z2 != 0) {
                    jArr[q50Var2.s] = dkc.H(Z2, q50Var2.i) - nanoTime;
                    q50Var2.s = (q50Var2.s + 1) % 10;
                    int i3 = q50Var2.t;
                    if (i3 < 10) {
                        q50Var2.t = i3 + 1;
                    }
                    q50Var2.l = nanoTime;
                    q50Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = q50Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        q50Var2.k = (jArr[i4] / i5) + q50Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    q50Var = q50Var2;
                    mobVar = mobVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = q50Var2.n;
            if (!q50Var2.g || (method = q50Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - q50Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = dkc.a;
                        try {
                            intValue = (num.intValue() * 1000) - q50Var2.f;
                            q50Var2.n = intValue;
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
                        q50Var2.n = max;
                        if (max > 10000000) {
                            vnd.f(str, "Ignoring impossibly large audio latency: " + max);
                            q50Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        q50Var2.m = method2;
                        q50Var2.o = nanoTime;
                        if (j6 == q50Var2.n) {
                        }
                        float f = q50Var2.i;
                        long b6 = q50Var2.b(nanoTime);
                        d50Var = e50Var.a;
                        d50Var2 = e50Var.a;
                        mobVar = mobVar2;
                        int i6 = e50Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        e50Var.g = nanoTime;
                        AudioTrack audioTrack3 = d50Var.a;
                        AudioTimestamp audioTimestamp2 = d50Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        d50Var3 = d50Var2;
                        b3 = 4;
                        b4 = e50Var.d;
                        if (b4 == 0) {
                        }
                        mobVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (e50Var.d != 2) {
                        }
                        q50 q50Var3 = q50Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = dkc.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    q50Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == q50Var2.n;
            float f2 = q50Var2.i;
            long b62 = q50Var2.b(nanoTime);
            d50Var = e50Var.a;
            d50Var2 = e50Var.a;
            mobVar = mobVar2;
            int i62 = e50Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - e50Var.g >= e50Var.f) {
                e50Var.g = nanoTime;
                AudioTrack audioTrack32 = d50Var.a;
                AudioTimestamp audioTimestamp22 = d50Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = d50Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (d50Var.f) {
                            d50Var.g += j8;
                            d50Var.f = false;
                        } else {
                            d50Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    d50Var.d = j7;
                    d50Var.e = j7 + d50Var.g + (d50Var.c << 32);
                }
                if (z3) {
                    q50Var = q50Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    v35 v35Var = e50Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = dkc.Z(i62, d50Var2.e) + dkc.D(nanoTime - (d50Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = d50Var.e;
                        v35Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((n50) v35Var.b).b();
                        HashSet hashSet = ux6.a;
                        vnd.f(str, str3);
                        e50Var.a(4);
                        q50Var = q50Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = d50Var.e;
                            v35Var.getClass();
                            q50Var = q50Var2;
                            d50Var3 = d50Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((n50) v35Var.b).b();
                            HashSet hashSet2 = ux6.a;
                            vnd.f(str, str4);
                            b3 = 4;
                            e50Var.a(4);
                        } else {
                            q50Var = q50Var2;
                            d50Var3 = d50Var2;
                            b3 = 4;
                            if (e50Var.d == 4) {
                                e50Var.a(0);
                            }
                        }
                        b4 = e50Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= e50Var.e) {
                                    e50Var.h = d50Var.e;
                                    e50Var.i = j13 / 1000;
                                    e50Var.a(1);
                                }
                            } else if (nanoTime - e50Var.e > j4) {
                                e50Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        fpb.b();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    e50Var.a(0);
                                }
                            } else if (!z3) {
                                e50Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = d50Var.e;
                            long j15 = e50Var.h;
                            if (j14 > j15) {
                                d50 d50Var4 = d50Var3;
                                if (Math.abs((dkc.D(nanoTime - (d50Var4.b.nanoTime / 1000), f2) + dkc.Z(i62, d50Var4.e)) - (dkc.D(nanoTime - e50Var.i, f2) + dkc.Z(i62, j15))) < 1000) {
                                    e50Var.a(2);
                                }
                            }
                            if (nanoTime - e50Var.e > 2000000) {
                                e50Var.a(3);
                            } else {
                                e50Var.h = d50Var.e;
                                e50Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            e50Var.a(0);
                        }
                    }
                }
                d50Var3 = d50Var2;
                b3 = 4;
                b4 = e50Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                q50Var = q50Var2;
                i = i2;
            }
        } else {
            j = b5;
            q50Var = q50Var2;
            mobVar = mobVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        mobVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = e50Var.d != 2;
        q50 q50Var32 = q50Var;
        if (z) {
            b = q50Var32.b(nanoTime22);
        } else {
            float f3 = q50Var32.i;
            d50 d50Var5 = e50Var.a;
            b = dkc.D(nanoTime22 - (d50Var5.b.nanoTime / j2), f3) + dkc.Z(e50Var.b, d50Var5.e);
        }
        j3 = b;
        Z = dkc.Z(i, j);
        if (j3 < Z) {
            q50Var32.e();
            e50Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = e50Var.d) != 0 && b2 != 1)) {
                q50Var32.d(j3);
            }
            long j16 = q50Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - q50Var32.y;
                long D = dkc.D(nanoTime22 - j16, q50Var32.i);
                long j18 = q50Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = dkc.j(j3, j18 - j19, j18 + j19);
                }
            }
            q50Var32.z = nanoTime22;
            q50Var32.y = j3;
        } else if (playState == 1) {
            q50Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = dkc.a;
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
            q50 q50Var = this.e;
            q50Var.A = true;
            q50Var.h.a.f = true;
        }
    }

    public final void f(cn8 cn8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = cn8Var.a();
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
        in6 in6Var;
        p50 p50Var;
        z00 z00Var;
        int i2;
        long j2 = j;
        v10 v10Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = nc3.k(v10Var.a, byteBuffer);
        }
        sc6 sc6Var = this.i;
        sc6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = sc6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > dkc.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                sc6Var.e(-1, new b10((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (v10Var.d) {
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
        if (z && (in6Var = this.c) != null && (z00Var = (p50Var = (p50) in6Var.a).h) != null) {
            w00 w00Var = w00.f;
            p50Var.g = w00Var;
            z00Var.n(w00Var);
        }
        throw new p10(write, z);
    }
}
