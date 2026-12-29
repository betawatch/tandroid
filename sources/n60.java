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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n60 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final t20 b;
    public final oag c;
    public i60 d;
    public final q60 e;
    public final boolean f;
    public final int g;
    public final m60 h;
    public final df6 i = new df6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public n60(AudioTrack audioTrack, t20 t20Var, oag oagVar, irb irbVar) {
        int i;
        this.a = audioTrack;
        this.b = t20Var;
        this.c = oagVar;
        int i2 = t20Var.a;
        boolean P = lbf.P(i2);
        this.f = P;
        if (P) {
            i = lbf.w(i2) * Integer.bitCount(t20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new q60(new kq6(this, (byte) 6), irbVar, audioTrack, t20Var.a, i, t20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && oagVar != null) {
            this.d = new i60(audioTrack, oagVar);
        }
        this.h = c() ? new m60(this) : null;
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
        q60 q60Var;
        irb irbVar;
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
        d60 d60Var;
        d60 d60Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        d60 d60Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        q60 q60Var2 = this.e;
        irb irbVar2 = q60Var2.b;
        int i2 = q60Var2.e;
        e60 e60Var = q60Var2.h;
        AudioTrack audioTrack2 = q60Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = q60Var2.c;
            irbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - q60Var2.l >= 30000) {
                long e02 = lbf.e0(i2, q60Var2.a());
                if (e02 != 0) {
                    jArr[q60Var2.s] = lbf.J(e02, q60Var2.i) - nanoTime;
                    q60Var2.s = (q60Var2.s + 1) % 10;
                    int i3 = q60Var2.t;
                    if (i3 < 10) {
                        q60Var2.t = i3 + 1;
                    }
                    q60Var2.l = nanoTime;
                    q60Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = q60Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        q60Var2.k = (jArr[i4] / i5) + q60Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    q60Var = q60Var2;
                    irbVar = irbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = q60Var2.n;
            if (!q60Var2.g || (method = q60Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - q60Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = lbf.a;
                        try {
                            intValue = (num.intValue() * 1000) - q60Var2.f;
                            q60Var2.n = intValue;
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
                        q60Var2.n = max;
                        if (max > 10000000) {
                            tgg.g(str, "Ignoring impossibly large audio latency: " + max);
                            q60Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        q60Var2.m = method2;
                        q60Var2.o = nanoTime;
                        if (j6 == q60Var2.n) {
                        }
                        float f = q60Var2.i;
                        long b6 = q60Var2.b(nanoTime);
                        d60Var = e60Var.a;
                        d60Var2 = e60Var.a;
                        irbVar = irbVar2;
                        int i6 = e60Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        e60Var.g = nanoTime;
                        AudioTrack audioTrack3 = d60Var.a;
                        AudioTimestamp audioTimestamp2 = d60Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        d60Var3 = d60Var2;
                        b3 = 4;
                        b4 = e60Var.d;
                        if (b4 == 0) {
                        }
                        irbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (e60Var.d != 2) {
                        }
                        q60 q60Var3 = q60Var;
                        if (z) {
                        }
                        j3 = b;
                        e0 = lbf.e0(i, j);
                        if (j3 < e0) {
                        }
                    }
                    q60Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == q60Var2.n;
            float f2 = q60Var2.i;
            long b62 = q60Var2.b(nanoTime);
            d60Var = e60Var.a;
            d60Var2 = e60Var.a;
            irbVar = irbVar2;
            int i62 = e60Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - e60Var.g >= e60Var.f) {
                e60Var.g = nanoTime;
                AudioTrack audioTrack32 = d60Var.a;
                AudioTimestamp audioTimestamp22 = d60Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = d60Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (d60Var.f) {
                            d60Var.g += j8;
                            d60Var.f = false;
                        } else {
                            d60Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    d60Var.d = j7;
                    d60Var.e = j7 + d60Var.g + (d60Var.c << 32);
                }
                if (z3) {
                    q60Var = q60Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    kq6 kq6Var = e60Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long e03 = lbf.e0(i62, d60Var2.e) + lbf.F(nanoTime - (d60Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = d60Var.e;
                        kq6Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((n60) kq6Var.b).b();
                        HashSet hashSet = v07.a;
                        tgg.g(str, str3);
                        e60Var.a(4);
                        q60Var = q60Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(e03 - j11) > 5000000) {
                            long j12 = d60Var.e;
                            kq6Var.getClass();
                            q60Var = q60Var2;
                            d60Var3 = d60Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((n60) kq6Var.b).b();
                            HashSet hashSet2 = v07.a;
                            tgg.g(str, str4);
                            b3 = 4;
                            e60Var.a(4);
                        } else {
                            q60Var = q60Var2;
                            d60Var3 = d60Var2;
                            b3 = 4;
                            if (e60Var.d == 4) {
                                e60Var.a(0);
                            }
                        }
                        b4 = e60Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= e60Var.e) {
                                    e60Var.h = d60Var.e;
                                    e60Var.i = j13 / 1000;
                                    e60Var.a(1);
                                }
                            } else if (nanoTime - e60Var.e > j4) {
                                e60Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        rfe.a();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    e60Var.a(0);
                                }
                            } else if (!z3) {
                                e60Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = d60Var.e;
                            long j15 = e60Var.h;
                            if (j14 > j15) {
                                d60 d60Var4 = d60Var3;
                                if (Math.abs((lbf.F(nanoTime - (d60Var4.b.nanoTime / 1000), f2) + lbf.e0(i62, d60Var4.e)) - (lbf.F(nanoTime - e60Var.i, f2) + lbf.e0(i62, j15))) < 1000) {
                                    e60Var.a(2);
                                }
                            }
                            if (nanoTime - e60Var.e > 2000000) {
                                e60Var.a(3);
                            } else {
                                e60Var.h = d60Var.e;
                                e60Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            e60Var.a(0);
                        }
                    }
                }
                d60Var3 = d60Var2;
                b3 = 4;
                b4 = e60Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                q60Var = q60Var2;
                i = i2;
            }
        } else {
            j = b5;
            q60Var = q60Var2;
            irbVar = irbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        irbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = e60Var.d != 2;
        q60 q60Var32 = q60Var;
        if (z) {
            b = q60Var32.b(nanoTime22);
        } else {
            float f3 = q60Var32.i;
            d60 d60Var5 = e60Var.a;
            b = lbf.F(nanoTime22 - (d60Var5.b.nanoTime / j2), f3) + lbf.e0(e60Var.b, d60Var5.e);
        }
        j3 = b;
        e0 = lbf.e0(i, j);
        if (j3 < e0) {
            q60Var32.e();
            e60Var.a(0);
            return e0;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = e60Var.d) != 0 && b2 != 1)) {
                q60Var32.d(j3);
            }
            long j16 = q60Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - q60Var32.y;
                long F = lbf.F(nanoTime22 - j16, q60Var32.i);
                long j18 = q60Var32.y + F;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (F * 10) / 100;
                    j3 = lbf.k(j3, j18 - j19, j18 + j19);
                }
            }
            q60Var32.z = nanoTime22;
            q60Var32.y = j3;
        } else if (playState == 1) {
            q60Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = lbf.a;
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
            q60 q60Var = this.e;
            q60Var.A = true;
            q60Var.h.a.f = true;
        }
    }

    public final void f(mq8 mq8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = mq8Var.a();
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
        oag oagVar;
        p60 p60Var;
        t10 t10Var;
        int i2;
        long j2 = j;
        t20 t20Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = sc3.k(t20Var.a, byteBuffer);
        }
        df6 df6Var = this.i;
        df6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = df6Var.b;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > lbf.s(audioTrack.getSampleRate(), a());
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                df6Var.e(-1, new jz((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (t20Var.d) {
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
        if (z && (oagVar = this.c) != null && (t10Var = (p60Var = (p60) oagVar.a).h) != null) {
            q10 q10Var = q10.f;
            p60Var.g = q10Var;
            t10Var.p(q10Var);
        }
        throw new n20(write, z);
    }
}
