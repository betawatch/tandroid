// default package

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uf3 implements r60 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public pd0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final z63 b;
    public boolean b0;
    public final nl1 c;
    public long c0;
    public final bqc d;
    public long d0;
    public final rcc e;
    public Handler e0;
    public final rcc f;
    public final zp9 g;
    public final ArrayDeque h;
    public byte i;
    public sf3 j;
    public final p11 k;
    public final p11 l;
    public jw8 m;
    public o60 n;
    public cm2 o;
    public cm2 p;
    public c50 q;
    public l30 r;
    public rf3 s;
    public e70 t;
    public e20 u;
    public tf3 v;
    public tf3 w;
    public ov8 x;
    public boolean y;
    public long z;

    public uf3(u50 u50Var) {
        int deviceId;
        Context context = (Context) u50Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = e20.i;
        this.b = (z63) u50Var.d;
        this.i = (byte) 0;
        this.r = (g70) u50Var.f;
        nl1 nl1Var = new nl1();
        this.c = nl1Var;
        bqc bqcVar = new bqc();
        bqcVar.m = swc.b;
        this.d = bqcVar;
        this.e = new rcc((byte) 1);
        this.f = new rcc((byte) 0);
        this.g = x06.v(bqcVar, nl1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new pd0();
        ov8 ov8Var = ov8.d;
        this.w = new tf3(ov8Var, 0L, 0L);
        this.x = ov8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new p11(this);
        this.l = new p11(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int k(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((sif.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int position = byteBuffer.position();
                    String str = swc.a;
                    int i14 = byteBuffer.getInt(position);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        i14 = Integer.reverseBytes(i14);
                    }
                    if ((i14 & (-2097152)) == -2097152 && (i6 = (i14 >>> 19) & 3) != 1 && (i7 = (i14 >>> 17) & 3) != 0) {
                        int i15 = (i14 >>> 12) & 15;
                        int i16 = (i14 >>> 10) & 3;
                        if (i15 != 0 && i15 != 15 && i16 != 3) {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        qe8.d();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                            if (i5 == -1) {
                                return i5;
                            }
                            qe8.d();
                            return 0;
                        }
                    }
                    i5 = -1;
                    if (i5 == -1) {
                    }
                    break;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int position2 = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i17 = position2;
                            while (true) {
                                if (i17 <= limit) {
                                    String str2 = swc.a;
                                    int i18 = byteBuffer.getInt(i17 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i18 = Integer.reverseBytes(i18);
                                    }
                                    if ((i18 & (-2)) == -126718022) {
                                        i8 = i17 - position2;
                                    } else {
                                        i17++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) << 4;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int position3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position3);
                            return fy7.e(new bh1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            qac.g(bxb.i(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return hk3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return TLObject.FLAG_12;
        }
        int position4 = byteBuffer.position();
        byte b5 = byteBuffer.get(position4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(position4 + 4) & 7) << 4;
                b2 = byteBuffer.get(position4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(position4 + 4) & 1) << 6;
                b = byteBuffer.get(position4 + 5);
            } else {
                i3 = (byteBuffer.get(position4 + 5) & 7) << 4;
                b2 = byteBuffer.get(position4 + 6);
            }
            i4 = b2 & 60;
            return ((i3 | (i4 >> 2)) + 1) << 5;
        }
        i3 = (byteBuffer.get(position4 + 5) & 1) << 6;
        b = byteBuffer.get(position4 + 4);
        i4 = b & 252;
        return ((i3 | (i4 >> 2)) + 1) << 5;
    }

    public final void A(pd0 pd0Var) {
        if (this.V.equals(pd0Var)) {
            return;
        }
        pd0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = pd0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00e3, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017d, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b8, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00eb, code lost:
    
        r9 = r9 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e5, code lost:
    
        r9 = (-r9) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d1, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0184, code lost:
    
        r9 = r9 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017f, code lost:
    
        r9 = (-r9) * (-2.1474836E9f);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        byte b;
        int i2;
        int i3;
        float i4;
        float f;
        double max;
        double d;
        tjf.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) swc.s(((k30) this.p.e).b, swc.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    cm2 cm2Var = this.p;
                    int i5 = ((k30) cm2Var.e).a;
                    int i6 = cm2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = swc.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                } else if (i5 == 21) {
                                    i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i5 != 22) {
                                    if (i5 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i5 == 1342177280) {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                        i2 = (byteBuffer.get() & 255) << 8;
                                    } else if (i5 != 1610612736) {
                                        if (i5 == 1879048192) {
                                            max = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        } else if (i5 == 1895825408) {
                                            i4 = swc.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                qac.e();
                                                return;
                                            }
                                            max = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                        }
                                        i3 = (int) d;
                                    } else {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                        i2 = byteBuffer.get() & 255;
                                    }
                                    i3 = i | i2;
                                } else {
                                    i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                }
                                i3 = (int) f;
                            } else {
                                i3 = ((byteBuffer.get() & 255) - 128) << 24;
                            }
                            int i8 = (int) ((i3 * i7) / j);
                            if (i5 != 2) {
                                byteBuffer2.put((byte) (i8 >> 16));
                                byteBuffer2.put((byte) (i8 >> 24));
                            } else if (i5 == 3) {
                                byteBuffer2.put((byte) ((i8 >> 24) + 128));
                            } else if (i5 != 4) {
                                if (i5 == 21) {
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 24));
                                } else if (i5 == 22) {
                                    byteBuffer2.put((byte) i8);
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 24));
                                } else if (i5 == 268435456) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                } else if (i5 == 1342177280) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 8));
                                } else if (i5 == 1610612736) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) i8);
                                } else if (i5 != 1879048192) {
                                    if (i5 == 1895825408) {
                                        byteBuffer2.putInt(Integer.reverseBytes(Float.floatToIntBits(i8 < 0 ? (-i8) / (-2.1474836E9f) : i8 / 2.1474836E9f)));
                                    } else {
                                        if (i5 != 1912602624) {
                                            qac.e();
                                            return;
                                        }
                                        byteBuffer2.putLong(Long.reverseBytes(Double.doubleToLongBits(i8 < 0 ? (-i8) / (-2.147483648E9d) : i8 / 2.147483647E9d)));
                                    }
                                } else if (i8 < 0) {
                                    byteBuffer2.putDouble((-i8) / (-2.147483648E9d));
                                } else {
                                    byteBuffer2.putDouble(i8 / 2.147483647E9d);
                                }
                            } else if (i8 < 0) {
                                byteBuffer2.putFloat((-i8) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i8 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i6) {
                                i7++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i82 = (int) ((i3 * i7) / j);
                        if (i5 != 2) {
                        }
                        if (byteBuffer.position() != position + i6) {
                        }
                    }
                    byteBuffer2.put(byteBuffer);
                    byteBuffer2.flip();
                    this.N = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.N = byteBuffer2;
        }
    }

    public final void C(ov8 ov8Var) {
        if (E()) {
            this.x = ov8Var;
            x();
            return;
        }
        ov8 ov8Var2 = new ov8(swc.i(ov8Var.a, 0.1f, 8.0f), swc.i(ov8Var.b, 0.1f, 8.0f));
        this.x = ov8Var2;
        tf3 tf3Var = new tf3(ov8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = tf3Var;
        } else {
            this.w = tf3Var;
        }
    }

    public final void D(long j) {
        long j2;
        cm2 cm2Var = this.p;
        this.q = (c50) cm2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((lbc) cm2Var.g) != lbc.a && cm2Var.h != null) {
                ibc ibcVar = new ibc();
                cm2 cm2Var2 = this.p;
                ((lbc) cm2Var2.g).g(cm2Var2.h, ibcVar);
                j2 += ibcVar.e;
            }
        }
        c50 c50Var = this.q;
        e50 e50Var = new e50();
        cm2 cm2Var3 = this.p;
        e50Var.b = (lbc) cm2Var3.g;
        e50Var.c = cm2Var3.h;
        e50Var.a = j2;
        c50Var.b(e50Var.a());
    }

    public final boolean E() {
        cm2 cm2Var = this.p;
        return cm2Var != null && ((k30) cm2Var.e).j;
    }

    public final void a(long j) {
        ov8 ov8Var;
        boolean E = E();
        boolean z = false;
        z63 z63Var = this.b;
        if (E) {
            ov8Var = ov8.d;
        } else {
            if (this.Y || !this.p.d()) {
                ov8Var = ov8.d;
            } else {
                int i = ((gx4) this.p.c).Q;
                ov8Var = this.x;
                s6b s6bVar = (s6b) z63Var.d;
                float f = ov8Var.a;
                tjf.f(f > 0.0f);
                if (s6bVar.d != f) {
                    s6bVar.d = f;
                    s6bVar.j = true;
                }
                float f2 = ov8Var.b;
                tjf.f(f2 > 0.0f);
                if (s6bVar.e != f2) {
                    s6bVar.e = f2;
                    s6bVar.j = true;
                }
            }
            this.x = ov8Var;
        }
        ov8 ov8Var2 = ov8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((gx4) this.p.c).Q;
            z = this.y;
            ((b3b) z63Var.c).j = z;
        }
        this.y = z;
        this.h.add(new tf3(ov8Var2, Math.max(0L, j), swc.e0(((k30) this.p.e).b, l())));
        D(j);
        o60 o60Var = this.n;
        if (o60Var != null) {
            o60Var.j(this.y);
        }
    }

    public final e70 b(k30 k30Var) {
        try {
            return ((g70) this.r).a(k30Var);
        } catch (i30 e) {
            n60 n60Var = new n60(k30Var.b, k30Var.c, k30Var.a, k30Var.f, (gx4) this.p.c, k30Var.e, e);
            o60 o60Var = this.n;
            if (o60Var == null) {
                throw n60Var;
            }
            o60Var.b0(n60Var);
            throw n60Var;
        }
    }

    public final void c(l60 l60Var) {
        int i;
        int i2;
        c50 c50Var;
        gx4 gx4Var;
        if (this.s == null && this.a != null) {
            rf3 rf3Var = new rf3(this);
            this.s = rf3Var;
            g70 g70Var = (g70) this.r;
            g70Var.f();
            il6 il6Var = g70Var.e;
            if (il6Var == null) {
                il6Var = new il6(Thread.currentThread());
                g70Var.e = il6Var;
            }
            il6Var.a(rf3Var);
        }
        gx4 gx4Var2 = l60Var.a;
        String str = gx4Var2.t;
        int i3 = gx4Var2.N;
        int i4 = gx4Var2.Q;
        if ("audio/raw".equals(str)) {
            tjf.f(swc.P(i4));
            int w = swc.w(i4) * i3;
            v06 v06Var = new v06(4);
            v06Var.d(this.g);
            v06Var.c(this.e);
            v06Var.f((h50[]) this.b.b);
            c50 c50Var2 = new c50(v06Var.g());
            if (c50Var2.equals(this.q)) {
                c50Var2 = this.q;
            }
            int i5 = gx4Var2.R;
            int i6 = gx4Var2.S;
            bqc bqcVar = this.d;
            bqcVar.i = i5;
            bqcVar.j = i6;
            this.c.i = l60Var.b;
            try {
                d50 a = c50Var2.a(new d50(gx4Var2));
                int i7 = a.b;
                int i8 = a.c;
                fx4 a2 = gx4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? gx4Var2.O : -1;
                gx4 gx4Var3 = new gx4(a2);
                int w2 = swc.w(i8) * i7;
                i = w;
                i2 = w2;
                c50Var = c50Var2;
                gx4Var = gx4Var3;
            } catch (g50 e) {
                throw new m60(e, gx4Var2);
            }
        } else {
            zv4 zv4Var = x06.b;
            i = -1;
            i2 = -1;
            c50Var = new c50(zp9.e);
            gx4Var = gx4Var2;
        }
        g30 i9 = i(gx4Var);
        gx4 gx4Var4 = (gx4) i9.a;
        try {
            k30 c = ((g70) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new m60(gx4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new m60(gx4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            lbc lbcVar = l60Var.c;
            qc7 qc7Var = l60Var.d;
            cm2 cm2Var = new cm2(gx4Var2, gx4Var, i, i2, c, c50Var, lbcVar, qc7Var != null ? qc7Var.a : null);
            if (p()) {
                this.o = cm2Var;
            } else {
                this.p = cm2Var;
            }
        } catch (f30 e2) {
            throw new m60(e2, gx4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        o60 o60Var;
        o60 o60Var2;
        boolean z;
        p11 p11Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) p11Var.c) != null) {
            ((g70) ((uf3) p11Var.d).r).getClass();
            synchronized (e70.s) {
                z = e70.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < p11Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            p11Var.c = null;
            p11Var.a = -9223372036854775807L;
            p11Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (o60Var2 = this.n) != null && !g && !this.b0) {
                    o60Var2.C();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            cm2 cm2Var = this.p;
            if (g) {
                if (!cm2Var.d()) {
                    tjf.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (cm2Var.d() || remaining2 <= 0) {
                return;
            }
            tjf.q(this.E > 0);
            long g0 = swc.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (e30 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((k30) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                q60 q60Var = new q60(e.a, (gx4) this.p.c, r2);
                o60Var = this.n;
                if (o60Var != null) {
                    o60Var.b0(q60Var);
                }
                if (!z2) {
                    throw q60Var;
                }
                p11Var.b(q60Var);
                return;
            }
            r2 = false;
            q60 q60Var2 = new q60(e.a, (gx4) this.p.c, r2);
            o60Var = this.n;
            if (o60Var != null) {
            }
            if (!z2) {
            }
        }
    }

    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.f()) {
            d(Long.MIN_VALUE);
            return this.N == null;
        }
        this.q.h();
        u(Long.MIN_VALUE);
        return this.q.e() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    public final void f() {
        z60 z60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new tf3(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            D(-9223372036854775807L);
            this.j = null;
            cm2 cm2Var = this.o;
            if (cm2Var != null) {
                this.p = cm2Var;
                this.o = null;
            }
            e70 e70Var = this.t;
            if (e70Var.e.d.getPlayState() == 3) {
                e70Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && e70Var.c()) {
                d70 d70Var = e70Var.h;
                d70Var.getClass();
                d70Var.a();
            }
            if (i >= 24 && (z60Var = e70Var.d) != null) {
                z60Var.b();
                e70Var.d = null;
            }
            AudioTrack audioTrack = e70Var.a;
            il6 il6Var = e70Var.i;
            Handler r = swc.r(null);
            synchronized (e70.s) {
                ScheduledExecutorService scheduledExecutorService = e70.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new iw2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    e70.t = scheduledExecutorService;
                }
                e70.u++;
                scheduledExecutorService.schedule(new z47((Object) audioTrack, (Object) r, (Object) il6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        p11 p11Var = this.l;
        p11Var.c = null;
        p11Var.a = -9223372036854775807L;
        p11Var.b = -9223372036854775807L;
        p11 p11Var2 = this.k;
        p11Var2.c = null;
        p11Var2.a = -9223372036854775807L;
        p11Var2.b = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final long g() {
        if (!p()) {
            return -9223372036854775807L;
        }
        if (this.p.d()) {
            return swc.e0(((k30) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = p8f.b(((k30) this.p.e).a);
        tjf.q(b != -2147483647);
        return swc.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), swc.e0(((k30) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((tf3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (tf3) arrayDeque.remove();
        }
        tf3 tf3Var = this.w;
        long j2 = min - tf3Var.c;
        long F = swc.F(j2, tf3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        z63 z63Var = this.b;
        if (isEmpty) {
            s6b s6bVar = (s6b) z63Var.d;
            if (s6bVar.isActive()) {
                if (s6bVar.o >= 1024) {
                    long j3 = s6bVar.n;
                    s6bVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = s6bVar.i.a;
                    int i2 = s6bVar.h.a;
                    long j4 = s6bVar.o;
                    j2 = i == i2 ? swc.g0(j2, o, j4, RoundingMode.DOWN) : swc.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (s6bVar.d * j2);
                }
            }
            tf3 tf3Var2 = this.w;
            j = tf3Var2.b + j2;
            tf3Var2.d = j2 - F;
        } else {
            tf3 tf3Var3 = this.w;
            j = tf3Var3.b + F + tf3Var3.d;
        }
        long j5 = ((b3b) z63Var.c).l;
        long e0 = swc.e0(((k30) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = swc.e0(((k30) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new dd2(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final g30 i(gx4 gx4Var) {
        g30 g30Var = new g30();
        g30Var.a = gx4Var;
        g30Var.b = e20.i;
        g30Var.e = 0;
        g30Var.f = -1;
        g30Var.b = this.u;
        g30Var.d = this.i != 0;
        g30Var.c = this.W;
        g30Var.e = this.T;
        g30Var.g = this.Y;
        g30Var.f = this.X;
        g30 g30Var2 = new g30();
        g30Var2.a = (gx4) g30Var.a;
        g30Var2.b = (e20) g30Var.b;
        g30Var2.c = (AudioDeviceInfo) g30Var.c;
        g30Var2.d = g30Var.d;
        g30Var2.e = g30Var.e;
        g30Var2.f = g30Var.f;
        g30Var2.g = g30Var.g;
        return g30Var2;
    }

    public final int j(gx4 gx4Var) {
        boolean z;
        if (!swc.P(gx4Var.Q) || gx4Var.Q == 2) {
            z = false;
        } else {
            fx4 a = gx4Var.a();
            a.P = 2;
            gx4Var = new gx4(a);
            z = true;
        }
        byte b = ((g70) this.r).b(i(gx4Var)).d;
        if (b != 1) {
            if (b != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long l() {
        if (!this.p.d()) {
            return this.C;
        }
        long j = this.B;
        long j2 = this.p.b;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
    
        if (r5 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x008c, code lost:
    
        if (o() == false) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(long j, int i, ByteBuffer byteBuffer) {
        long j2;
        ByteBuffer byteBuffer2 = this.L;
        tjf.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    k30 k30Var = (k30) this.p.e;
                    i((gx4) this.o.d);
                    if (!((k30) this.o.e).equals(k30Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                e70 e70Var = this.t;
                if (e70Var != null && e70Var.c() && ((k30) this.p.e).k) {
                    this.t.e();
                    e70 e70Var2 = this.t;
                    gx4 gx4Var = (gx4) this.p.c;
                    e70Var2.d(gx4Var.R, gx4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        p11 p11Var = this.k;
        if (!p) {
            try {
            } catch (n60 e) {
                if (e.a) {
                    throw e;
                }
                p11Var.b(e);
                return false;
            }
        }
        p11Var.c = null;
        p11Var.a = -9223372036854775807L;
        p11Var.b = -9223372036854775807L;
        if (this.H) {
            this.I = Math.max(0L, j);
            this.G = false;
            this.H = false;
            if (E()) {
                x();
            }
            a(j);
            if (this.R) {
                r();
            }
        }
        if (this.L == null) {
            tjf.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((k30) this.p.e).a, byteBuffer);
                    this.D = k;
                }
                if (this.v != null) {
                    if (e()) {
                        a(j);
                        this.v = null;
                    }
                    return false;
                }
                long j3 = this.I;
                cm2 cm2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = swc.e0(((gx4) cm2Var.c).P, (cm2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    o60 o60Var = this.n;
                    if (o60Var != null) {
                        StringBuilder o = k09.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        o60Var.b0(new p60(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        o60 o60Var2 = this.n;
                        if (o60Var2 != null && j4 != 0) {
                            o60Var2.d0();
                        }
                    }
                    return false;
                }
                if (this.p.d()) {
                    this.z += byteBuffer.remaining();
                } else {
                    this.A = (this.D * i) + this.A;
                }
                this.L = byteBuffer;
                this.M = i;
                this.E = byteBuffer.remaining();
                this.F = 0L;
            }
            return true;
        }
        j2 = -9223372036854775807L;
        u(j);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        e70 e70Var3 = this.t;
        h70 h70Var = e70Var3.e;
        long b = e70Var3.b();
        if (h70Var.v != j2 && b > 0) {
            h70Var.b.getClass();
            if (SystemClock.elapsedRealtime() - h70Var.v >= 200) {
                b2e.g("DefaultAudioSink", "Resetting stalled audio output");
                f();
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        if (!p()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.t.c() && this.Q) {
            return false;
        }
        long l = l();
        long a = this.t.a();
        e70 e70Var = this.t;
        e70Var.getClass();
        return l > swc.s(e70Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        e70 e70Var;
        boolean z;
        p11 p11Var = this.k;
        if (((Exception) p11Var.c) != null) {
            ((g70) ((uf3) p11Var.d).r).getClass();
            synchronized (e70.s) {
                z = e70.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < p11Var.b) {
                return false;
            }
        }
        try {
            e70Var = b((k30) this.p.e);
        } catch (n60 e) {
            k30 k30Var = (k30) this.p.e;
            int i = k30Var.f;
            boolean P = swc.P(k30Var.a);
            cm2 cm2Var = this.p;
            if (P) {
                b = ((k30) cm2Var.e).b * cm2Var.b;
            } else {
                int i2 = ((gx4) cm2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = p8f.b(((k30) cm2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            k30 k30Var2 = (k30) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(k30Var2.b, k30Var2.c, k30Var2.a));
            int i3 = this.p.b;
            if (i3 == -1) {
                i3 = 1;
            }
            while (i > max) {
                i = Math.max(max, i / 2);
                int i4 = i % i3;
                if (i4 != 0) {
                    i = (i3 - i4) + i;
                }
                j30 a = ((k30) this.p.e).a();
                a.f = i;
                k30 k30Var3 = new k30(a);
                try {
                    e70 b2 = b(k30Var3);
                    this.p = this.p.c(k30Var3);
                    e70Var = b2;
                } catch (n60 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((k30) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = e70Var;
        sf3 sf3Var = new sf3(this, (k30) this.p.e);
        this.j = sf3Var;
        e70Var.i.a(sf3Var);
        if (this.t.c()) {
            cm2 cm2Var2 = this.p;
            if (((k30) cm2Var2.e).k) {
                e70 e70Var2 = this.t;
                gx4 gx4Var = (gx4) cm2Var2.c;
                e70Var2.d(gx4Var.R, gx4Var.S);
            }
        }
        jw8 jw8Var = this.m;
        if (jw8Var != null) {
            this.t.f(jw8Var);
        }
        if (p()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        boolean z2 = audioSessionId != this.T;
        this.T = audioSessionId;
        o60 o60Var = this.n;
        if (o60Var != null) {
            Object obj = this.p.e;
            o60Var.Q(new jxe());
            if (z2) {
                this.U = true;
                cm2 cm2Var3 = this.p;
                j30 a2 = ((k30) cm2Var3.e).a();
                a2.h = this.T;
                this.p = cm2Var3.c(new k30(a2));
                cm2 cm2Var4 = this.o;
                if (cm2Var4 != null) {
                    j30 a3 = ((k30) cm2Var4.e).a();
                    a3.h = this.T;
                    this.o = cm2Var4.c(new k30(a3));
                }
                this.n.h(this.T);
            }
        }
        return true;
    }

    public final boolean p() {
        return this.t != null;
    }

    public final void q() {
        this.R = false;
        if (p()) {
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            h70Var.e();
            if (h70Var.u == -9223372036854775807L) {
                h70Var.h.a(0);
            }
            h70Var.w = h70Var.a();
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            if (h70Var.u != -9223372036854775807L) {
                h70Var.b.getClass();
                h70Var.u = swc.X(SystemClock.elapsedRealtime());
            }
            h70Var.j = swc.e0(h70Var.e, h70Var.a());
            h70Var.h.a(0);
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.play();
            }
        }
    }

    public final void s() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.t.c()) {
            this.Q = false;
        }
        e70 e70Var = this.t;
        if (e70Var.j) {
            return;
        }
        e70Var.j = true;
        h70 h70Var = e70Var.e;
        long b = e70Var.b();
        h70Var.w = h70Var.a();
        h70Var.b.getClass();
        h70Var.u = swc.X(SystemClock.elapsedRealtime());
        h70Var.x = b;
        e70Var.a.stop();
        e70Var.o = 0;
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long j) {
        d(j);
        if (this.N == null) {
            if (!this.q.f()) {
                ByteBuffer byteBuffer = this.L;
                if (byteBuffer != null) {
                    B(byteBuffer);
                    d(j);
                    return;
                }
                return;
            }
            while (!this.q.e()) {
                do {
                    ByteBuffer d = this.q.d();
                    if (d.hasRemaining()) {
                        B(d);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer2 = this.L;
                        if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                            return;
                        } else {
                            this.q.i(this.L);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        cm2 cm2Var = this.p;
        if (cm2Var != null) {
            cm2 cm2Var2 = this.o;
            if (cm2Var2 != null) {
                this.p = cm2Var2;
                this.o = null;
                cm2Var = cm2Var2;
            }
            try {
                this.p = this.p.c(((g70) this.r).c(i((gx4) cm2Var.d)));
            } catch (f30 e) {
                wfa.q(new m60(e, (gx4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        zv4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((h50) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        c50 c50Var = this.q;
        if (c50Var != null) {
            c50Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            e70 e70Var = this.t;
            ov8 ov8Var = this.x;
            AudioTrack audioTrack = e70Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(swc.i(ov8Var.a, 0.1f, 8.0f)).setPitch(swc.i(ov8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                b2e.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            h70 h70Var = e70Var.e;
            h70Var.i = audioTrack.getPlaybackParams().getSpeed();
            h70Var.h.a(0);
            h70Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new ov8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(l30 l30Var) {
        if (l30Var.equals(this.r)) {
            return;
        }
        ((g70) this.r).d();
        this.r = l30Var;
        rf3 rf3Var = this.s;
        if (rf3Var != null) {
            g70 g70Var = (g70) l30Var;
            g70Var.f();
            il6 il6Var = g70Var.e;
            if (il6Var == null) {
                il6Var = new il6(Thread.currentThread());
                g70Var.e = il6Var;
            }
            il6Var.a(rf3Var);
        }
        v();
    }

    public final void z(int i) {
        if (this.U) {
            if (this.T != i) {
                return;
            } else {
                this.U = false;
            }
        }
        if (this.T != i) {
            this.T = i;
            this.S = i != 0;
            v();
        }
    }
}
