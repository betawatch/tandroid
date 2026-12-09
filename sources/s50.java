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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final a20 b;
    public final oo6 c;
    public n50 d;
    public final v50 e;
    public final boolean f;
    public final int g;
    public final r50 h;
    public final xd6 i = new xd6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public s50(AudioTrack audioTrack, a20 a20Var, oo6 oo6Var, ipb ipbVar) {
        int i;
        this.a = audioTrack;
        this.b = a20Var;
        this.c = oo6Var;
        int i2 = a20Var.a;
        boolean N = wkc.N(i2);
        this.f = N;
        if (N) {
            i = wkc.u(i2) * Integer.bitCount(a20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new v50(new a55(this, (byte) 7), ipbVar, audioTrack, a20Var.a, i, a20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && oo6Var != null) {
            this.d = new n50(audioTrack, oo6Var);
        }
        this.h = c() ? new r50(this) : null;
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
        v50 v50Var;
        ipb ipbVar;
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
        i50 i50Var;
        i50 i50Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        i50 i50Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        v50 v50Var2 = this.e;
        ipb ipbVar2 = v50Var2.b;
        int i2 = v50Var2.e;
        j50 j50Var = v50Var2.h;
        AudioTrack audioTrack2 = v50Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = v50Var2.c;
            ipbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - v50Var2.l >= 30000) {
                long Z2 = wkc.Z(i2, v50Var2.a());
                if (Z2 != 0) {
                    jArr[v50Var2.s] = wkc.H(Z2, v50Var2.i) - nanoTime;
                    v50Var2.s = (v50Var2.s + 1) % 10;
                    int i3 = v50Var2.t;
                    if (i3 < 10) {
                        v50Var2.t = i3 + 1;
                    }
                    v50Var2.l = nanoTime;
                    v50Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = v50Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        v50Var2.k = (jArr[i4] / i5) + v50Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    v50Var = v50Var2;
                    ipbVar = ipbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = v50Var2.n;
            if (!v50Var2.g || (method = v50Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - v50Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = wkc.a;
                        try {
                            intValue = (num.intValue() * 1000) - v50Var2.f;
                            v50Var2.n = intValue;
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
                        v50Var2.n = max;
                        if (max > 10000000) {
                            ood.f(str, "Ignoring impossibly large audio latency: " + max);
                            v50Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        v50Var2.m = method2;
                        v50Var2.o = nanoTime;
                        if (j6 == v50Var2.n) {
                        }
                        float f = v50Var2.i;
                        long b6 = v50Var2.b(nanoTime);
                        i50Var = j50Var.a;
                        i50Var2 = j50Var.a;
                        ipbVar = ipbVar2;
                        int i6 = j50Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        j50Var.g = nanoTime;
                        AudioTrack audioTrack3 = i50Var.a;
                        AudioTimestamp audioTimestamp2 = i50Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        i50Var3 = i50Var2;
                        b3 = 4;
                        b4 = j50Var.d;
                        if (b4 == 0) {
                        }
                        ipbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (j50Var.d != 2) {
                        }
                        v50 v50Var3 = v50Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = wkc.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    v50Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == v50Var2.n;
            float f2 = v50Var2.i;
            long b62 = v50Var2.b(nanoTime);
            i50Var = j50Var.a;
            i50Var2 = j50Var.a;
            ipbVar = ipbVar2;
            int i62 = j50Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - j50Var.g >= j50Var.f) {
                j50Var.g = nanoTime;
                AudioTrack audioTrack32 = i50Var.a;
                AudioTimestamp audioTimestamp22 = i50Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = i50Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (i50Var.f) {
                            i50Var.g += j8;
                            i50Var.f = false;
                        } else {
                            i50Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    i50Var.d = j7;
                    i50Var.e = j7 + i50Var.g + (i50Var.c << 32);
                }
                if (z3) {
                    v50Var = v50Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    a55 a55Var = j50Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = wkc.Z(i62, i50Var2.e) + wkc.D(nanoTime - (i50Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = i50Var.e;
                        a55Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((s50) a55Var.b).b();
                        HashSet hashSet = zy6.a;
                        ood.f(str, str3);
                        j50Var.a(4);
                        v50Var = v50Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = i50Var.e;
                            a55Var.getClass();
                            v50Var = v50Var2;
                            i50Var3 = i50Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((s50) a55Var.b).b();
                            HashSet hashSet2 = zy6.a;
                            ood.f(str, str4);
                            b3 = 4;
                            j50Var.a(4);
                        } else {
                            v50Var = v50Var2;
                            i50Var3 = i50Var2;
                            b3 = 4;
                            if (j50Var.d == 4) {
                                j50Var.a(0);
                            }
                        }
                        b4 = j50Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= j50Var.e) {
                                    j50Var.h = i50Var.e;
                                    j50Var.i = j13 / 1000;
                                    j50Var.a(1);
                                }
                            } else if (nanoTime - j50Var.e > j4) {
                                j50Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        bqb.b();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    j50Var.a(0);
                                }
                            } else if (!z3) {
                                j50Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = i50Var.e;
                            long j15 = j50Var.h;
                            if (j14 > j15) {
                                i50 i50Var4 = i50Var3;
                                if (Math.abs((wkc.D(nanoTime - (i50Var4.b.nanoTime / 1000), f2) + wkc.Z(i62, i50Var4.e)) - (wkc.D(nanoTime - j50Var.i, f2) + wkc.Z(i62, j15))) < 1000) {
                                    j50Var.a(2);
                                }
                            }
                            if (nanoTime - j50Var.e > 2000000) {
                                j50Var.a(3);
                            } else {
                                j50Var.h = i50Var.e;
                                j50Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            j50Var.a(0);
                        }
                    }
                }
                i50Var3 = i50Var2;
                b3 = 4;
                b4 = j50Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                v50Var = v50Var2;
                i = i2;
            }
        } else {
            j = b5;
            v50Var = v50Var2;
            ipbVar = ipbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        ipbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = j50Var.d != 2;
        v50 v50Var32 = v50Var;
        if (z) {
            b = v50Var32.b(nanoTime22);
        } else {
            float f3 = v50Var32.i;
            i50 i50Var5 = j50Var.a;
            b = wkc.D(nanoTime22 - (i50Var5.b.nanoTime / j2), f3) + wkc.Z(j50Var.b, i50Var5.e);
        }
        j3 = b;
        Z = wkc.Z(i, j);
        if (j3 < Z) {
            v50Var32.e();
            j50Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = j50Var.d) != 0 && b2 != 1)) {
                v50Var32.d(j3);
            }
            long j16 = v50Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - v50Var32.y;
                long D = wkc.D(nanoTime22 - j16, v50Var32.i);
                long j18 = v50Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = wkc.j(j3, j18 - j19, j18 + j19);
                }
            }
            v50Var32.z = nanoTime22;
            v50Var32.y = j3;
        } else if (playState == 1) {
            v50Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = wkc.a;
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
            v50 v50Var = this.e;
            v50Var.A = true;
            v50Var.h.a.f = true;
        }
    }

    public final void f(jo8 jo8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = jo8Var.a();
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
        oo6 oo6Var;
        u50 u50Var;
        e10 e10Var;
        int i2;
        long j2 = j;
        a20 a20Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = sc3.k(a20Var.a, byteBuffer);
        }
        xd6 xd6Var = this.i;
        xd6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = xd6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > wkc.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                xd6Var.e(-1, new g10((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (a20Var.d) {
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
        if (z && (oo6Var = this.c) != null && (e10Var = (u50Var = (u50) oo6Var.a).h) != null) {
            b10 b10Var = b10.f;
            u50Var.g = b10Var;
            e10Var.n(b10Var);
        }
        throw new u10(write, z);
    }
}
