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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i60 {
    public static final Object s = new Object();
    public static ScheduledExecutorService t;
    public static int u;
    public final AudioTrack a;
    public final o20 b;
    public final dig c;
    public d60 d;
    public final l60 e;
    public final boolean f;
    public final int g;
    public final h60 h;
    public final pb6 i = new pb6(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public i60(AudioTrack audioTrack, o20 o20Var, dig digVar, xjb xjbVar) {
        int i;
        this.a = audioTrack;
        this.b = o20Var;
        this.c = digVar;
        int i2 = o20Var.a;
        boolean P = pjf.P(i2);
        this.f = P;
        if (P) {
            i = pjf.w(i2) * Integer.bitCount(o20Var.c);
            this.g = i;
        } else {
            i = -1;
            this.g = -1;
        }
        this.e = new l60(new tm6(this, (byte) 6), xjbVar, audioTrack, o20Var.a, i, o20Var.f);
        if (Build.VERSION.SDK_INT >= 24 && digVar != null) {
            this.d = new d60(audioTrack, digVar);
        }
        this.h = c() ? new h60(this) : null;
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
        l60 l60Var;
        xjb xjbVar;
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
        y50 y50Var;
        y50 y50Var2;
        boolean timestamp;
        boolean z3;
        long j5;
        AudioTimestamp audioTimestamp;
        y50 y50Var3;
        byte b3;
        byte b4;
        Method method;
        Method method2;
        long intValue;
        long b5 = b();
        l60 l60Var2 = this.e;
        xjb xjbVar2 = l60Var2.b;
        int i2 = l60Var2.e;
        z50 z50Var = l60Var2.h;
        AudioTrack audioTrack2 = l60Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = l60Var2.c;
            xjbVar2.getClass();
            j2 = 1000;
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - l60Var2.l >= 30000) {
                long e02 = pjf.e0(i2, l60Var2.a());
                if (e02 != 0) {
                    jArr[l60Var2.s] = pjf.J(e02, l60Var2.i) - nanoTime;
                    l60Var2.s = (l60Var2.s + 1) % 10;
                    int i3 = l60Var2.t;
                    if (i3 < 10) {
                        l60Var2.t = i3 + 1;
                    }
                    l60Var2.l = nanoTime;
                    l60Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = l60Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        l60Var2.k = (jArr[i4] / i5) + l60Var2.k;
                        i4++;
                    }
                } else {
                    j = b5;
                    l60Var = l60Var2;
                    xjbVar = xjbVar2;
                    i = i2;
                    audioTrack = audioTrack2;
                }
            }
            long j6 = l60Var2.n;
            if (!l60Var2.g || (method = l60Var2.m) == null) {
                str = "AudioTrackAudioOutput";
                j4 = 500000;
            } else {
                j4 = 500000;
                if (nanoTime - l60Var2.o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str2 = pjf.a;
                        try {
                            intValue = (num.intValue() * 1000) - l60Var2.f;
                            l60Var2.n = intValue;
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
                        l60Var2.n = max;
                        if (max > 10000000) {
                            log.g(str, "Ignoring impossibly large audio latency: " + max);
                            l60Var2.n = 0L;
                        }
                    } catch (Exception unused3) {
                        method2 = null;
                        l60Var2.m = method2;
                        l60Var2.o = nanoTime;
                        if (j6 == l60Var2.n) {
                        }
                        float f = l60Var2.i;
                        long b6 = l60Var2.b(nanoTime);
                        y50Var = z50Var.a;
                        y50Var2 = z50Var.a;
                        xjbVar = xjbVar2;
                        int i6 = z50Var.b;
                        audioTrack = audioTrack2;
                        if (z2) {
                        }
                        z50Var.g = nanoTime;
                        AudioTrack audioTrack3 = y50Var.a;
                        AudioTimestamp audioTimestamp2 = y50Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        j = b5;
                        if (timestamp) {
                        }
                        if (z3) {
                        }
                        y50Var3 = y50Var2;
                        b3 = 4;
                        b4 = z50Var.d;
                        if (b4 == 0) {
                        }
                        xjbVar.getClass();
                        long nanoTime2 = System.nanoTime() / j2;
                        if (z50Var.d != 2) {
                        }
                        l60 l60Var3 = l60Var;
                        if (z) {
                        }
                        j3 = b;
                        e0 = pjf.e0(i, j);
                        if (j3 < e0) {
                        }
                    }
                    l60Var2.o = nanoTime;
                } else {
                    str = "AudioTrackAudioOutput";
                }
            }
            z2 = j6 == l60Var2.n;
            float f2 = l60Var2.i;
            long b62 = l60Var2.b(nanoTime);
            y50Var = z50Var.a;
            y50Var2 = z50Var.a;
            xjbVar = xjbVar2;
            int i62 = z50Var.b;
            audioTrack = audioTrack2;
            if (!z2 || nanoTime - z50Var.g >= z50Var.f) {
                z50Var.g = nanoTime;
                AudioTrack audioTrack32 = y50Var.a;
                AudioTimestamp audioTimestamp22 = y50Var.b;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                j = b5;
                if (timestamp) {
                    z3 = timestamp;
                    j5 = b62;
                } else {
                    long j7 = audioTimestamp22.framePosition;
                    j5 = b62;
                    long j8 = y50Var.d;
                    if (j8 > j7) {
                        z3 = timestamp;
                        if (y50Var.f) {
                            y50Var.g += j8;
                            y50Var.f = false;
                        } else {
                            y50Var.c++;
                        }
                    } else {
                        z3 = timestamp;
                    }
                    y50Var.d = j7;
                    y50Var.e = j7 + y50Var.g + (y50Var.c << 32);
                }
                if (z3) {
                    l60Var = l60Var2;
                    i = i2;
                    audioTimestamp = audioTimestamp22;
                } else {
                    tm6 tm6Var = z50Var.c;
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    audioTimestamp = audioTimestamp22;
                    long e03 = pjf.e0(i62, y50Var2.e) + pjf.F(nanoTime - (y50Var2.b.nanoTime / 1000), f2);
                    if (Math.abs(j9 - nanoTime) > 5000000) {
                        long j10 = y50Var.e;
                        tm6Var.getClass();
                        i = i2;
                        String str3 = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j9 + ", " + nanoTime + ", " + j5 + ", " + ((i60) tm6Var.b).b();
                        HashSet hashSet = xw6.a;
                        log.g(str, str3);
                        z50Var.a(4);
                        l60Var = l60Var2;
                    } else {
                        long j11 = j5;
                        i = i2;
                        if (Math.abs(e03 - j11) > 5000000) {
                            long j12 = y50Var.e;
                            tm6Var.getClass();
                            l60Var = l60Var2;
                            y50Var3 = y50Var2;
                            String str4 = "Spurious audio timestamp (frame position mismatch): " + j12 + ", " + j9 + ", " + nanoTime + ", " + j11 + ", " + ((i60) tm6Var.b).b();
                            HashSet hashSet2 = xw6.a;
                            log.g(str, str4);
                            b3 = 4;
                            z50Var.a(4);
                        } else {
                            l60Var = l60Var2;
                            y50Var3 = y50Var2;
                            b3 = 4;
                            if (z50Var.d == 4) {
                                z50Var.a(0);
                            }
                        }
                        b4 = z50Var.d;
                        if (b4 == 0) {
                            AudioTimestamp audioTimestamp3 = audioTimestamp;
                            if (z3) {
                                long j13 = audioTimestamp3.nanoTime;
                                if (j13 / 1000 >= z50Var.e) {
                                    z50Var.h = y50Var.e;
                                    z50Var.i = j13 / 1000;
                                    z50Var.a(1);
                                }
                            } else if (nanoTime - z50Var.e > j4) {
                                z50Var.a(3);
                            }
                        } else if (b4 != 1) {
                            if (b4 != 2) {
                                if (b4 != 3) {
                                    if (b4 != b3) {
                                        une.a();
                                        return 0L;
                                    }
                                } else if (z3) {
                                    z50Var.a(0);
                                }
                            } else if (!z3) {
                                z50Var.a(0);
                            }
                        } else if (z3) {
                            long j14 = y50Var.e;
                            long j15 = z50Var.h;
                            if (j14 > j15) {
                                y50 y50Var4 = y50Var3;
                                if (Math.abs((pjf.F(nanoTime - (y50Var4.b.nanoTime / 1000), f2) + pjf.e0(i62, y50Var4.e)) - (pjf.F(nanoTime - z50Var.i, f2) + pjf.e0(i62, j15))) < 1000) {
                                    z50Var.a(2);
                                }
                            }
                            if (nanoTime - z50Var.e > 2000000) {
                                z50Var.a(3);
                            } else {
                                z50Var.h = y50Var.e;
                                z50Var.i = audioTimestamp.nanoTime / 1000;
                            }
                        } else {
                            z50Var.a(0);
                        }
                    }
                }
                y50Var3 = y50Var2;
                b3 = 4;
                b4 = z50Var.d;
                if (b4 == 0) {
                }
            } else {
                j = b5;
                l60Var = l60Var2;
                i = i2;
            }
        } else {
            j = b5;
            l60Var = l60Var2;
            xjbVar = xjbVar2;
            i = i2;
            audioTrack = audioTrack2;
            j2 = 1000;
        }
        xjbVar.getClass();
        long nanoTime22 = System.nanoTime() / j2;
        z = z50Var.d != 2;
        l60 l60Var32 = l60Var;
        if (z) {
            b = l60Var32.b(nanoTime22);
        } else {
            float f3 = l60Var32.i;
            y50 y50Var5 = z50Var.a;
            b = pjf.F(nanoTime22 - (y50Var5.b.nanoTime / j2), f3) + pjf.e0(z50Var.b, y50Var5.e);
        }
        j3 = b;
        e0 = pjf.e0(i, j);
        if (j3 < e0) {
            l60Var32.e();
            z50Var.a(0);
            return e0;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z || ((b2 = z50Var.d) != 0 && b2 != 1)) {
                l60Var32.d(j3);
            }
            long j16 = l60Var32.z;
            if (j16 != -9223372036854775807L) {
                long j17 = j3 - l60Var32.y;
                long F = pjf.F(nanoTime22 - j16, l60Var32.i);
                long j18 = l60Var32.y + F;
                long abs = Math.abs(j18 - j3);
                if (j17 != 0 && abs < 1000000) {
                    long j19 = (F * 10) / 100;
                    j3 = pjf.k(j3, j18 - j19, j18 + j19);
                }
            }
            l60Var32.z = nanoTime22;
            l60Var32.y = j3;
        } else if (playState == 1) {
            l60Var32.d(j3);
        }
        return j3;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = pjf.a;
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
            l60 l60Var = this.e;
            l60Var.A = true;
            l60Var.h.a.f = true;
        }
    }

    public final void f(sl8 sl8Var) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT >= 31) {
            LogSessionId a = sl8Var.a();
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
        dig digVar;
        k60 k60Var;
        o10 o10Var;
        int i2;
        long j2 = j;
        o20 o20Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = db3.k(o20Var.a, byteBuffer);
        }
        pb6 pb6Var = this.i;
        pb6Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = pb6Var.b;
        AudioTrack audioTrack2 = this.a;
        if (currentThread == thread) {
            long b = b();
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = audioTrack2.getUnderrunCount();
                audioTrack = audioTrack2;
            } else {
                boolean z3 = this.r;
                audioTrack = audioTrack2;
                boolean z4 = b > pjf.s(audioTrack.getSampleRate(), a());
                this.r = z4;
                i2 = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.q : this.q + 1;
            }
            boolean z5 = i2 > this.q;
            this.q = i2;
            if (z5) {
                pb6Var.e(-1, new fz((byte) 4));
            }
        } else {
            audioTrack = audioTrack2;
        }
        int remaining = byteBuffer.remaining();
        if (o20Var.d) {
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
        if (z && (digVar = this.c) != null && (o10Var = (k60Var = (k60) digVar.a).h) != null) {
            l10 l10Var = l10.f;
            k60Var.g = l10Var;
            o10Var.p(l10Var);
        }
        throw new i20(write, z);
    }
}
