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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class of3 implements p60 {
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
    public nd0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final t63 b;
    public boolean b0;
    public final jl1 c;
    public long c0;
    public final oae d;
    public long d0;
    public final gxd e;
    public Handler e0;
    public final gxd f;
    public final tq9 g;
    public final ArrayDeque h;
    public byte i;
    public mf3 j;
    public final k11 k;
    public final k11 l;
    public ex8 m;
    public m60 n;
    public vl2 o;
    public vl2 p;
    public a50 q;
    public j30 r;
    public lf3 s;
    public c70 t;
    public c20 u;
    public nf3 v;
    public nf3 w;
    public jw8 x;
    public boolean y;
    public long z;

    public of3(s50 s50Var) {
        int deviceId;
        Context context = (Context) s50Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = c20.i;
        this.b = (t63) s50Var.d;
        this.i = (byte) 0;
        this.r = (e70) s50Var.f;
        jl1 jl1Var = new jl1();
        this.c = jl1Var;
        oae oaeVar = new oae();
        oaeVar.m = ghe.b;
        this.d = oaeVar;
        this.e = new gxd((byte) 1);
        this.f = new gxd((byte) 0);
        this.g = t06.v(oaeVar, jl1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new nd0();
        jw8 jw8Var = jw8.d;
        this.w = new nf3(jw8Var, 0L, 0L);
        this.x = jw8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new k11(this);
        this.l = new k11(this);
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
            return (int) ((h3h.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = ghe.a;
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
                                        lf8.d();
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
                            lf8.d();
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
                                    String str2 = ghe.a;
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
                            return qy7.e(new xg1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            dld.b(ayb.i(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ak3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(nd0 nd0Var) {
        if (this.V.equals(nd0Var)) {
            return;
        }
        nd0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = nd0Var;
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
        i4h.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) ghe.s(((i30) this.p.e).b, ghe.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    vl2 vl2Var = this.p;
                    int i5 = ((i30) vl2Var.e).a;
                    int i6 = vl2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = ghe.i(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            i4 = ghe.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                dld.a();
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
                                            dld.a();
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

    public final void C(jw8 jw8Var) {
        if (E()) {
            this.x = jw8Var;
            x();
            return;
        }
        jw8 jw8Var2 = new jw8(ghe.i(jw8Var.a, 0.1f, 8.0f), ghe.i(jw8Var.b, 0.1f, 8.0f));
        this.x = jw8Var2;
        nf3 nf3Var = new nf3(jw8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = nf3Var;
        } else {
            this.w = nf3Var;
        }
    }

    public final void D(long j) {
        long j2;
        vl2 vl2Var = this.p;
        this.q = (a50) vl2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((awd) vl2Var.g) != awd.a && vl2Var.h != null) {
                xvd xvdVar = new xvd();
                vl2 vl2Var2 = this.p;
                ((awd) vl2Var2.g).g(vl2Var2.h, xvdVar);
                j2 += xvdVar.e;
            }
        }
        a50 a50Var = this.q;
        c50 c50Var = new c50((byte) 0);
        vl2 vl2Var3 = this.p;
        c50Var.b = (awd) vl2Var3.g;
        c50Var.c = vl2Var3.h;
        c50Var.a = j2;
        a50Var.b(c50Var.a());
    }

    public final boolean E() {
        vl2 vl2Var = this.p;
        return vl2Var != null && ((i30) vl2Var.e).j;
    }

    public final void a(long j) {
        jw8 jw8Var;
        boolean E = E();
        boolean z = false;
        t63 t63Var = this.b;
        if (E) {
            jw8Var = jw8.d;
        } else {
            if (this.Y || !this.p.d()) {
                jw8Var = jw8.d;
            } else {
                int i = ((cx4) this.p.c).Q;
                jw8Var = this.x;
                k7b k7bVar = (k7b) t63Var.d;
                float f = jw8Var.a;
                i4h.f(f > 0.0f);
                if (k7bVar.d != f) {
                    k7bVar.d = f;
                    k7bVar.j = true;
                }
                float f2 = jw8Var.b;
                i4h.f(f2 > 0.0f);
                if (k7bVar.e != f2) {
                    k7bVar.e = f2;
                    k7bVar.j = true;
                }
            }
            this.x = jw8Var;
        }
        jw8 jw8Var2 = jw8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((cx4) this.p.c).Q;
            z = this.y;
            ((t3b) t63Var.c).j = z;
        }
        this.y = z;
        this.h.add(new nf3(jw8Var2, Math.max(0L, j), ghe.e0(((i30) this.p.e).b, l())));
        D(j);
        m60 m60Var = this.n;
        if (m60Var != null) {
            m60Var.k(this.y);
        }
    }

    public final c70 b(i30 i30Var) {
        try {
            return ((e70) this.r).a(i30Var);
        } catch (g30 e) {
            l60 l60Var = new l60(i30Var.b, i30Var.c, i30Var.a, i30Var.f, (cx4) this.p.c, i30Var.e, e);
            m60 m60Var = this.n;
            if (m60Var == null) {
                throw l60Var;
            }
            m60Var.n0(l60Var);
            throw l60Var;
        }
    }

    public final void c(j60 j60Var) {
        int i;
        int i2;
        a50 a50Var;
        cx4 cx4Var;
        if (this.s == null && this.a != null) {
            lf3 lf3Var = new lf3(this);
            this.s = lf3Var;
            e70 e70Var = (e70) this.r;
            e70Var.f();
            el6 el6Var = e70Var.e;
            if (el6Var == null) {
                el6Var = new el6(Thread.currentThread());
                e70Var.e = el6Var;
            }
            el6Var.a(lf3Var);
        }
        cx4 cx4Var2 = j60Var.a;
        String str = cx4Var2.t;
        int i3 = cx4Var2.N;
        int i4 = cx4Var2.Q;
        if ("audio/raw".equals(str)) {
            i4h.f(ghe.P(i4));
            int w = ghe.w(i4) * i3;
            r06 r06Var = new r06(4);
            r06Var.d(this.g);
            r06Var.c(this.e);
            r06Var.f((f50[]) this.b.b);
            a50 a50Var2 = new a50(r06Var.g());
            if (a50Var2.equals(this.q)) {
                a50Var2 = this.q;
            }
            int i5 = cx4Var2.R;
            int i6 = cx4Var2.S;
            oae oaeVar = this.d;
            oaeVar.i = i5;
            oaeVar.j = i6;
            this.c.i = j60Var.b;
            try {
                b50 a = a50Var2.a(new b50(cx4Var2));
                int i7 = a.b;
                int i8 = a.c;
                bx4 a2 = cx4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? cx4Var2.O : -1;
                cx4 cx4Var3 = new cx4(a2);
                int w2 = ghe.w(i8) * i7;
                i = w;
                i2 = w2;
                a50Var = a50Var2;
                cx4Var = cx4Var3;
            } catch (e50 e) {
                throw new k60(e, cx4Var2);
            }
        } else {
            vv4 vv4Var = t06.b;
            i = -1;
            i2 = -1;
            a50Var = new a50(tq9.e);
            cx4Var = cx4Var2;
        }
        e30 i9 = i(cx4Var);
        cx4 cx4Var4 = (cx4) i9.a;
        try {
            i30 c = ((e70) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new k60(cx4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new k60(cx4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            awd awdVar = j60Var.c;
            xc7 xc7Var = j60Var.d;
            vl2 vl2Var = new vl2(cx4Var2, cx4Var, i, i2, c, a50Var, awdVar, xc7Var != null ? xc7Var.a : null);
            if (p()) {
                this.o = vl2Var;
            } else {
                this.p = vl2Var;
            }
        } catch (d30 e2) {
            throw new k60(e2, cx4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        m60 m60Var;
        m60 m60Var2;
        boolean z;
        k11 k11Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) k11Var.c) != null) {
            ((e70) ((of3) k11Var.d).r).getClass();
            synchronized (c70.s) {
                z = c70.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < k11Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            k11Var.c = null;
            k11Var.a = -9223372036854775807L;
            k11Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (m60Var2 = this.n) != null && !g && !this.b0) {
                    m60Var2.K();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            vl2 vl2Var = this.p;
            if (g) {
                if (!vl2Var.d()) {
                    i4h.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (vl2Var.d() || remaining2 <= 0) {
                return;
            }
            i4h.q(this.E > 0);
            long g0 = ghe.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (c30 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((i30) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                o60 o60Var = new o60(e.a, (cx4) this.p.c, r2);
                m60Var = this.n;
                if (m60Var != null) {
                    m60Var.n0(o60Var);
                }
                if (!z2) {
                    throw o60Var;
                }
                k11Var.b(o60Var);
                return;
            }
            r2 = false;
            o60 o60Var2 = new o60(e.a, (cx4) this.p.c, r2);
            m60Var = this.n;
            if (m60Var != null) {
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
        x60 x60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new nf3(this.x, 0L, 0L);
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
            vl2 vl2Var = this.o;
            if (vl2Var != null) {
                this.p = vl2Var;
                this.o = null;
            }
            c70 c70Var = this.t;
            if (c70Var.e.d.getPlayState() == 3) {
                c70Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && c70Var.c()) {
                b70 b70Var = c70Var.h;
                b70Var.getClass();
                b70Var.a();
            }
            if (i >= 24 && (x60Var = c70Var.d) != null) {
                x60Var.b();
                c70Var.d = null;
            }
            AudioTrack audioTrack = c70Var.a;
            el6 el6Var = c70Var.i;
            Handler r = ghe.r(null);
            synchronized (c70.s) {
                ScheduledExecutorService scheduledExecutorService = c70.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new cw2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    c70.t = scheduledExecutorService;
                }
                c70.u++;
                scheduledExecutorService.schedule(new h57((Object) audioTrack, (Object) r, (Object) el6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        k11 k11Var = this.l;
        k11Var.c = null;
        k11Var.a = -9223372036854775807L;
        k11Var.b = -9223372036854775807L;
        k11 k11Var2 = this.k;
        k11Var2.c = null;
        k11Var2.a = -9223372036854775807L;
        k11Var2.b = -9223372036854775807L;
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
            return ghe.e0(((i30) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = etg.b(((i30) this.p.e).a);
        i4h.q(b != -2147483647);
        return ghe.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), ghe.e0(((i30) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((nf3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (nf3) arrayDeque.remove();
        }
        nf3 nf3Var = this.w;
        long j2 = min - nf3Var.c;
        long F = ghe.F(j2, nf3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        t63 t63Var = this.b;
        if (isEmpty) {
            k7b k7bVar = (k7b) t63Var.d;
            if (k7bVar.isActive()) {
                if (k7bVar.o >= 1024) {
                    long j3 = k7bVar.n;
                    k7bVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = k7bVar.i.a;
                    int i2 = k7bVar.h.a;
                    long j4 = k7bVar.o;
                    j2 = i == i2 ? ghe.g0(j2, o, j4, RoundingMode.DOWN) : ghe.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (k7bVar.d * j2);
                }
            }
            nf3 nf3Var2 = this.w;
            j = nf3Var2.b + j2;
            nf3Var2.d = j2 - F;
        } else {
            nf3 nf3Var3 = this.w;
            j = nf3Var3.b + F + nf3Var3.d;
        }
        long j5 = ((t3b) t63Var.c).l;
        long e0 = ghe.e0(((i30) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = ghe.e0(((i30) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new xc2(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final e30 i(cx4 cx4Var) {
        e30 e30Var = new e30();
        e30Var.a = cx4Var;
        e30Var.b = c20.i;
        e30Var.e = 0;
        e30Var.f = -1;
        e30Var.b = this.u;
        e30Var.d = this.i != 0;
        e30Var.c = this.W;
        e30Var.e = this.T;
        e30Var.g = this.Y;
        e30Var.f = this.X;
        e30 e30Var2 = new e30();
        e30Var2.a = (cx4) e30Var.a;
        e30Var2.b = (c20) e30Var.b;
        e30Var2.c = (AudioDeviceInfo) e30Var.c;
        e30Var2.d = e30Var.d;
        e30Var2.e = e30Var.e;
        e30Var2.f = e30Var.f;
        e30Var2.g = e30Var.g;
        return e30Var2;
    }

    public final int j(cx4 cx4Var) {
        boolean z;
        if (!ghe.P(cx4Var.Q) || cx4Var.Q == 2) {
            z = false;
        } else {
            bx4 a = cx4Var.a();
            a.P = 2;
            cx4Var = new cx4(a);
            z = true;
        }
        byte b = ((e70) this.r).b(i(cx4Var)).d;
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
        i4h.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    i30 i30Var = (i30) this.p.e;
                    i((cx4) this.o.d);
                    if (!((i30) this.o.e).equals(i30Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                c70 c70Var = this.t;
                if (c70Var != null && c70Var.c() && ((i30) this.p.e).k) {
                    this.t.e();
                    c70 c70Var2 = this.t;
                    cx4 cx4Var = (cx4) this.p.c;
                    c70Var2.d(cx4Var.R, cx4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        k11 k11Var = this.k;
        if (!p) {
            try {
            } catch (l60 e) {
                if (e.a) {
                    throw e;
                }
                k11Var.b(e);
                return false;
            }
        }
        k11Var.c = null;
        k11Var.a = -9223372036854775807L;
        k11Var.b = -9223372036854775807L;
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
            i4h.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((i30) this.p.e).a, byteBuffer);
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
                vl2 vl2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = ghe.e0(((cx4) vl2Var.c).P, (vl2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    m60 m60Var = this.n;
                    if (m60Var != null) {
                        StringBuilder o = g19.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        m60Var.n0(new n60(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        m60 m60Var2 = this.n;
                        if (m60Var2 != null && j4 != 0) {
                            m60Var2.o0();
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
        c70 c70Var3 = this.t;
        f70 f70Var = c70Var3.e;
        long b = c70Var3.b();
        if (f70Var.v != j2 && b > 0) {
            f70Var.b.getClass();
            if (SystemClock.elapsedRealtime() - f70Var.v >= 200) {
                rmf.g("DefaultAudioSink", "Resetting stalled audio output");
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
        c70 c70Var = this.t;
        c70Var.getClass();
        return l > ghe.s(c70Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        c70 c70Var;
        boolean z;
        k11 k11Var = this.k;
        if (((Exception) k11Var.c) != null) {
            ((e70) ((of3) k11Var.d).r).getClass();
            synchronized (c70.s) {
                z = c70.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < k11Var.b) {
                return false;
            }
        }
        try {
            c70Var = b((i30) this.p.e);
        } catch (l60 e) {
            i30 i30Var = (i30) this.p.e;
            int i = i30Var.f;
            boolean P = ghe.P(i30Var.a);
            vl2 vl2Var = this.p;
            if (P) {
                b = ((i30) vl2Var.e).b * vl2Var.b;
            } else {
                int i2 = ((cx4) vl2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = etg.b(((i30) vl2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            i30 i30Var2 = (i30) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(i30Var2.b, i30Var2.c, i30Var2.a));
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
                h30 a = ((i30) this.p.e).a();
                a.f = i;
                i30 i30Var3 = new i30(a);
                try {
                    c70 b2 = b(i30Var3);
                    this.p = this.p.c(i30Var3);
                    c70Var = b2;
                } catch (l60 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((i30) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = c70Var;
        mf3 mf3Var = new mf3(this, (i30) this.p.e);
        this.j = mf3Var;
        c70Var.i.a(mf3Var);
        if (this.t.c()) {
            vl2 vl2Var2 = this.p;
            if (((i30) vl2Var2.e).k) {
                c70 c70Var2 = this.t;
                cx4 cx4Var = (cx4) vl2Var2.c;
                c70Var2.d(cx4Var.R, cx4Var.S);
            }
        }
        ex8 ex8Var = this.m;
        if (ex8Var != null) {
            this.t.f(ex8Var);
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
        m60 m60Var = this.n;
        if (m60Var != null) {
            Object obj = this.p.e;
            m60Var.Z(new yhg());
            if (z2) {
                this.U = true;
                vl2 vl2Var3 = this.p;
                h30 a2 = ((i30) vl2Var3.e).a();
                a2.h = this.T;
                this.p = vl2Var3.c(new i30(a2));
                vl2 vl2Var4 = this.o;
                if (vl2Var4 != null) {
                    h30 a3 = ((i30) vl2Var4.e).a();
                    a3.h = this.T;
                    this.o = vl2Var4.c(new i30(a3));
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
            c70 c70Var = this.t;
            f70 f70Var = c70Var.e;
            f70Var.e();
            if (f70Var.u == -9223372036854775807L) {
                f70Var.h.a(0);
            }
            f70Var.w = f70Var.a();
            if (!c70Var.j || c70Var.c()) {
                c70Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            c70 c70Var = this.t;
            f70 f70Var = c70Var.e;
            if (f70Var.u != -9223372036854775807L) {
                f70Var.b.getClass();
                f70Var.u = ghe.X(SystemClock.elapsedRealtime());
            }
            f70Var.j = ghe.e0(f70Var.e, f70Var.a());
            f70Var.h.a(0);
            if (!c70Var.j || c70Var.c()) {
                c70Var.a.play();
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
        c70 c70Var = this.t;
        if (c70Var.j) {
            return;
        }
        c70Var.j = true;
        f70 f70Var = c70Var.e;
        long b = c70Var.b();
        f70Var.w = f70Var.a();
        f70Var.b.getClass();
        f70Var.u = ghe.X(SystemClock.elapsedRealtime());
        f70Var.x = b;
        c70Var.a.stop();
        c70Var.o = 0;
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
        vl2 vl2Var = this.p;
        if (vl2Var != null) {
            vl2 vl2Var2 = this.o;
            if (vl2Var2 != null) {
                this.p = vl2Var2;
                this.o = null;
                vl2Var = vl2Var2;
            }
            try {
                this.p = this.p.c(((e70) this.r).c(i((cx4) vl2Var.d)));
            } catch (d30 e) {
                oga.r(new k60(e, (cx4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        vv4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((f50) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        a50 a50Var = this.q;
        if (a50Var != null) {
            a50Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            c70 c70Var = this.t;
            jw8 jw8Var = this.x;
            AudioTrack audioTrack = c70Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ghe.i(jw8Var.a, 0.1f, 8.0f)).setPitch(ghe.i(jw8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                rmf.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            f70 f70Var = c70Var.e;
            f70Var.i = audioTrack.getPlaybackParams().getSpeed();
            f70Var.h.a(0);
            f70Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new jw8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(j30 j30Var) {
        if (j30Var.equals(this.r)) {
            return;
        }
        ((e70) this.r).d();
        this.r = j30Var;
        lf3 lf3Var = this.s;
        if (lf3Var != null) {
            e70 e70Var = (e70) j30Var;
            e70Var.f();
            el6 el6Var = e70Var.e;
            if (el6Var == null) {
                el6Var = new el6(Thread.currentThread());
                e70Var.e = el6Var;
            }
            el6Var.a(lf3Var);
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
