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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e70 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final k30 b;
    public final bw6 c;
    public z60 d;
    public final h70 e;
    public final boolean f;
    public final int g;
    public final d70 h;
    public final il6 i = new il6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public e70(AudioTrack audioTrack, k30 k30Var, bw6 bw6Var, yzb yzbVar) {
        int i;
        this.a = audioTrack;
        this.b = k30Var;
        this.c = bw6Var;
        int i2 = k30Var.a;
        boolean P = swc.P(i2);
        this.f = P;
        if (P) {
            i = swc.w(i2) * Integer.bitCount(k30Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new h70(new ob5(this), yzbVar, audioTrack, k30Var.a, i, k30Var.f);
        if (Build.VERSION.SDK_INT >= 24 && bw6Var != null) {
            this.d = new z60(audioTrack, bw6Var);
        }
        this.h = c() ? new d70(this) : null;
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
        h70 h70Var;
        yzb yzbVar;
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
        u60 u60Var;
        u60 u60Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        u60 u60Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        h70 h70Var2 = this.e;
        yzb yzbVar2 = h70Var2.b;
        int i2 = h70Var2.e;
        v60 v60Var = h70Var2.h;
        AudioTrack audioTrack2 = h70Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = h70Var2.c;
            yzbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - h70Var2.l >= 30000) {
                long e02 = swc.e0(i2, h70Var2.a());
                if (e02 != 0) {
                    jArr[h70Var2.s] = swc.J(e02, h70Var2.i) - nanoTime;
                    h70Var2.s = (h70Var2.s + 1) % 10;
                    int i3 = h70Var2.t;
                    if (i3 < 10) {
                        h70Var2.t = i3 + 1;
                    }
                    h70Var2.l = nanoTime;
                    h70Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = h70Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        h70Var2.k = (jArr[i4] / i5) + h70Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    h70Var = h70Var2;
                    yzbVar = yzbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = h70Var2.n;
            if (!h70Var2.g || (method = h70Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - h70Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = swc.a;
                        try {
                            intValue = (num.intValue() * 1000) - h70Var2.f;
                            h70Var2.n = intValue;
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
                        h70Var2.n = max;
                        if (max > 10000000) {
                            b2e.g(str, "Ignoring impossibly large audio latency: " + max);
                            h70Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        h70Var2.m = method2;
                        h70Var2.o = nanoTime;
                        if (j6 == h70Var2.n) {
                        }
                        float f = h70Var2.i;
                        long b6 = h70Var2.b(nanoTime);
                        u60Var = v60Var.a;
                        u60Var2 = v60Var.a;
                        yzbVar = yzbVar2;
                        int i6 = v60Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        v60Var.g = nanoTime;
                        AudioTrack audioTrack3 = u60Var.a;
                        AudioTimestamp audioTimestamp2 = u60Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        u60Var3 = u60Var2;
                        b3 = 4;
                        b4 = v60Var.d;
                        if (b4 == 0) {
                        }
                        yzbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (v60Var.d != 2) {
                        }
                        h70 h70Var3 = h70Var;
                        if (z) {
                        }
                        j3 = b;
                        e0 = swc.e0(i, j);
                        if (j3 < e0) {
                        }
                    }
                    h70Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == h70Var2.n;
            float f2 = h70Var2.i;
            long b62 = h70Var2.b(nanoTime);
            u60Var = v60Var.a;
            u60Var2 = v60Var.a;
            yzbVar = yzbVar2;
            int i62 = v60Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - v60Var.g >= v60Var.f) {
                v60Var.g = nanoTime;
                AudioTrack audioTrack32 = u60Var.a;
                AudioTimestamp audioTimestamp22 = u60Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = u60Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (u60Var.f) {
                            u60Var.g += j8;
                            u60Var.f = false;
                        } else {
                            u60Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    u60Var.d = j7;
                    u60Var.e = j7 + u60Var.g + (u60Var.c << 32);
                }
                if (z3) {
                    h70Var = h70Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    ob5 ob5Var = v60Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long e03 = swc.e0(i62, u60Var2.e) + swc.F(nanoTime - (u60Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = u60Var.e;
                        ob5Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((e70) ob5Var.a).b();
                        HashSet hashSet = e67.a;
                        b2e.g(str, str3);
                        v60Var.a(4);
                        h70Var = h70Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(e03 - j11) > 5000000) {
                            long j12 = u60Var.e;
                            ob5Var.getClass();
                            h70Var = h70Var2;
                            u60Var3 = u60Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((e70) ob5Var.a).b();
                            HashSet hashSet2 = e67.a;
                            b2e.g(str, str4);
                            b3 = 4;
                            v60Var.a(4);
                        } else {
                            h70Var = h70Var2;
                            u60Var3 = u60Var2;
                            b3 = 4;
                            if (v60Var.d == 4) {
                                v60Var.a(0);
                            }
                        }
                        b4 = v60Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= v60Var.e) {
                                    v60Var.h = u60Var.e;
                                    v60Var.i = j13 / 1000;
                                    v60Var.a(1);
                                }
                            } else if (nanoTime - v60Var.e > j4) {
                                v60Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        qac.e();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    v60Var.a(0);
                                }
                            } else if (!z3) {
                                v60Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = u60Var.e;
                            long j15 = v60Var.h;
                            if (j14 > j15) {
                                u60 u60Var4 = u60Var3;
                                if (Math.abs((swc.F(nanoTime - (u60Var4.b.nanoTime / 1000), f2) + swc.e0(i62, u60Var4.e)) - (swc.F(nanoTime - v60Var.i, f2) + swc.e0(i62, j15))) < 1000) {
                                    v60Var.a(2);
                                }
                            }
                            if (nanoTime - v60Var.e > 2000000) {
                                v60Var.a(3);
                            } else {
                                v60Var.h = u60Var.e;
                                v60Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            v60Var.a(0);
                        }
                    }
                }
                u60Var3 = u60Var2;
                b3 = 4;
                b4 = v60Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                h70Var = h70Var2;
                i = i2;
            }
        } else {
            j = b5;
            h70Var = h70Var2;
            yzbVar = yzbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        yzbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = v60Var.d != 2;
        h70 h70Var32 = h70Var;
        if (z) {
            b = h70Var32.b(nanoTime22);
        } else {
            float f3 = h70Var32.i;
            u60 u60Var5 = v60Var.a;
            b = swc.F(nanoTime22 - (u60Var5.b.nanoTime / j2), f3) + swc.e0(v60Var.b, u60Var5.e);
        }
        j3 = b;
        e0 = swc.e0(i, j);
        if (j3 < e0) {
            h70Var32.e();
            v60Var.a(0);
            return e0;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = v60Var.d) != 0 && b2 != 1)) {
                h70Var32.d(j3);
            }
            long j16 = h70Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - h70Var32.y;
                long F = swc.F(nanoTime22 - j16, h70Var32.i);
                long j18 = h70Var32.y + F;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (F * 10) / 100;
                    j3 = swc.k(j3, j18 - j19, j18 + j19);
                }
            }
            h70Var32.z = nanoTime22;
            h70Var32.y = j3;
        } else if (playState == 1) {
            h70Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = swc.a;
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
            h70 h70Var = this.e;
            h70Var.A = true;
            h70Var.h.a.f = true;
        }
    }

    public final void f(jw8 jw8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = jw8Var.a();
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
        bw6 bw6Var;
        g70 g70Var;
        k20 k20Var;
        int i2;
        long j2 = j;
        k30 k30Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = uf3.k(k30Var.a, byteBuffer);
        }
        il6 il6Var = this.i;
        il6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = il6Var.b;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > swc.s(audioTrack.getSampleRate(), a());
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                il6Var.e(-1, new a00((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (k30Var.d) {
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
        if (z && (bw6Var = this.c) != null && (k20Var = (g70Var = (g70) bw6Var.a).h) != null) {
            h20 h20Var = h20.f;
            g70Var.g = h20Var;
            k20Var.p(h20Var);
        }
        throw new e30(write, z);
    }
}
