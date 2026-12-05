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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i50 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final q10 b;
    public final ng9 c;
    public d50 d;
    public final l50 e;
    public final boolean f;
    public final int g;
    public final h50 h;
    public final nc6 i = new nc6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public i50(AudioTrack audioTrack, q10 q10Var, ng9 ng9Var, eob eobVar) {
        int i;
        this.a = audioTrack;
        this.b = q10Var;
        this.c = ng9Var;
        int i2 = q10Var.a;
        boolean N = wjc.N(i2);
        this.f = N;
        if (N) {
            i = wjc.u(i2) * Integer.bitCount(q10Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new l50(new p35(this), eobVar, audioTrack, q10Var.a, i, q10Var.f);
        if (Build.VERSION.SDK_INT >= 24 && ng9Var != null) {
            this.d = new d50(audioTrack, ng9Var);
        }
        this.h = c() ? new h50(this) : null;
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
        l50 l50Var;
        eob eobVar;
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
        y40 y40Var;
        y40 y40Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        y40 y40Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        l50 l50Var2 = this.e;
        eob eobVar2 = l50Var2.b;
        int i2 = l50Var2.e;
        z40 z40Var = l50Var2.h;
        AudioTrack audioTrack2 = l50Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = l50Var2.c;
            eobVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - l50Var2.l >= 30000) {
                long Z2 = wjc.Z(i2, l50Var2.a());
                if (Z2 != 0) {
                    jArr[l50Var2.s] = wjc.H(Z2, l50Var2.i) - nanoTime;
                    l50Var2.s = (l50Var2.s + 1) % 10;
                    int i3 = l50Var2.t;
                    if (i3 < 10) {
                        l50Var2.t = i3 + 1;
                    }
                    l50Var2.l = nanoTime;
                    l50Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = l50Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        l50Var2.k = (jArr[i4] / i5) + l50Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    l50Var = l50Var2;
                    eobVar = eobVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = l50Var2.n;
            if (!l50Var2.g || (method = l50Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - l50Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = wjc.a;
                        try {
                            intValue = (num.intValue() * 1000) - l50Var2.f;
                            l50Var2.n = intValue;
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
                        l50Var2.n = max;
                        if (max > 10000000) {
                            qnd.f(str, "Ignoring impossibly large audio latency: " + max);
                            l50Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        l50Var2.m = method2;
                        l50Var2.o = nanoTime;
                        if (j6 == l50Var2.n) {
                        }
                        float f = l50Var2.i;
                        long b6 = l50Var2.b(nanoTime);
                        y40Var = z40Var.a;
                        y40Var2 = z40Var.a;
                        eobVar = eobVar2;
                        int i6 = z40Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        z40Var.g = nanoTime;
                        AudioTrack audioTrack3 = y40Var.a;
                        AudioTimestamp audioTimestamp2 = y40Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        y40Var3 = y40Var2;
                        b3 = 4;
                        b4 = z40Var.d;
                        if (b4 == 0) {
                        }
                        eobVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (z40Var.d != 2) {
                        }
                        l50 l50Var3 = l50Var;
                        if (z) {
                        }
                        j3 = b;
                        Z = wjc.Z(i, j);
                        if (j3 < Z) {
                        }
                    }
                    l50Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == l50Var2.n;
            float f2 = l50Var2.i;
            long b62 = l50Var2.b(nanoTime);
            y40Var = z40Var.a;
            y40Var2 = z40Var.a;
            eobVar = eobVar2;
            int i62 = z40Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - z40Var.g >= z40Var.f) {
                z40Var.g = nanoTime;
                AudioTrack audioTrack32 = y40Var.a;
                AudioTimestamp audioTimestamp22 = y40Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = y40Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (y40Var.f) {
                            y40Var.g += j8;
                            y40Var.f = false;
                        } else {
                            y40Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    y40Var.d = j7;
                    y40Var.e = j7 + y40Var.g + (y40Var.c << 32);
                }
                if (z3) {
                    l50Var = l50Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    p35 p35Var = z40Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long Z3 = wjc.Z(i62, y40Var2.e) + wjc.D(nanoTime - (y40Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = y40Var.e;
                        p35Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((i50) p35Var.a).b();
                        HashSet hashSet = ox6.a;
                        qnd.f(str, str3);
                        z40Var.a(4);
                        l50Var = l50Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(Z3 - j11) > 5000000) {
                            long j12 = y40Var.e;
                            p35Var.getClass();
                            l50Var = l50Var2;
                            y40Var3 = y40Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((i50) p35Var.a).b();
                            HashSet hashSet2 = ox6.a;
                            qnd.f(str, str4);
                            b3 = 4;
                            z40Var.a(4);
                        } else {
                            l50Var = l50Var2;
                            y40Var3 = y40Var2;
                            b3 = 4;
                            if (z40Var.d == 4) {
                                z40Var.a(0);
                            }
                        }
                        b4 = z40Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= z40Var.e) {
                                    z40Var.h = y40Var.e;
                                    z40Var.i = j13 / 1000;
                                    z40Var.a(1);
                                }
                            } else if (nanoTime - z40Var.e > j4) {
                                z40Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        xob.b();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    z40Var.a(0);
                                }
                            } else if (!z3) {
                                z40Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = y40Var.e;
                            long j15 = z40Var.h;
                            if (j14 > j15) {
                                y40 y40Var4 = y40Var3;
                                if (Math.abs((wjc.D(nanoTime - (y40Var4.b.nanoTime / 1000), f2) + wjc.Z(i62, y40Var4.e)) - (wjc.D(nanoTime - z40Var.i, f2) + wjc.Z(i62, j15))) < 1000) {
                                    z40Var.a(2);
                                }
                            }
                            if (nanoTime - z40Var.e > 2000000) {
                                z40Var.a(3);
                            } else {
                                z40Var.h = y40Var.e;
                                z40Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            z40Var.a(0);
                        }
                    }
                }
                y40Var3 = y40Var2;
                b3 = 4;
                b4 = z40Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                l50Var = l50Var2;
                i = i2;
            }
        } else {
            j = b5;
            l50Var = l50Var2;
            eobVar = eobVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        eobVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = z40Var.d != 2;
        l50 l50Var32 = l50Var;
        if (z) {
            b = l50Var32.b(nanoTime22);
        } else {
            float f3 = l50Var32.i;
            y40 y40Var5 = z40Var.a;
            b = wjc.D(nanoTime22 - (y40Var5.b.nanoTime / j2), f3) + wjc.Z(z40Var.b, y40Var5.e);
        }
        j3 = b;
        Z = wjc.Z(i, j);
        if (j3 < Z) {
            l50Var32.e();
            z40Var.a(0);
            return Z;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = z40Var.d) != 0 && b2 != 1)) {
                l50Var32.d(j3);
            }
            long j16 = l50Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - l50Var32.y;
                long D = wjc.D(nanoTime22 - j16, l50Var32.i);
                long j18 = l50Var32.y + D;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (D * 10) / 100;
                    j3 = wjc.j(j3, j18 - j19, j18 + j19);
                }
            }
            l50Var32.z = nanoTime22;
            l50Var32.y = j3;
        } else if (playState == 1) {
            l50Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = wjc.a;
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
            l50 l50Var = this.e;
            l50Var.A = true;
            l50Var.h.a.f = true;
        }
    }

    public final void f(vm8 vm8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = vm8Var.a();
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
        ng9 ng9Var;
        k50 k50Var;
        u00 u00Var;
        int i2;
        long j2 = j;
        q10 q10Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = ic3.k(q10Var.a, byteBuffer);
        }
        nc6 nc6Var = this.i;
        nc6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = nc6Var.a;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > wjc.b0(a(), (long) audioTrack2.getSampleRate(), 1000000L, RoundingMode.UP);
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                nc6Var.e(-1, new w00((byte) 2));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (q10Var.d) {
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
        if (z && (ng9Var = this.c) != null && (u00Var = (k50Var = (k50) ng9Var.b).h) != null) {
            r00 r00Var = r00.f;
            k50Var.g = r00Var;
            u00Var.n(r00Var);
        }
        throw new k10(write, z);
    }
}
