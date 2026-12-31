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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class db3 implements v50 {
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
    public sc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final oh2 b;
    public boolean b0;
    public final ij1 c;
    public long c0;
    public final fdf d;
    public long d0;
    public final e0f e;
    public Handler e0;
    public final e0f f;
    public final wd9 g;
    public final ArrayDeque h;
    public byte i;
    public bb3 j;
    public final yz0 k;
    public final yz0 l;
    public sl8 m;
    public s50 n;
    public xh2 o;
    public xh2 p;
    public g40 q;
    public p20 r;
    public ab3 s;
    public i60 t;
    public i10 u;
    public cb3 v;
    public cb3 w;
    public xk8 x;
    public boolean y;
    public long z;

    public db3(y40 y40Var) {
        int deviceId;
        Context context = (Context) y40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = i10.i;
        this.b = (oh2) y40Var.d;
        this.i = (byte) 0;
        this.r = (k60) y40Var.f;
        ij1 ij1Var = new ij1();
        this.c = ij1Var;
        fdf fdfVar = new fdf();
        fdfVar.m = pjf.b;
        this.d = fdfVar;
        this.e = new e0f((byte) 1);
        this.f = new e0f((byte) 0);
        this.g = vr5.v(fdfVar, ij1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new sc0();
        xk8 xk8Var = xk8.d;
        this.w = new cb3(xk8Var, 0L, 0L);
        this.x = xk8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new yz0(this);
        this.l = new yz0(this);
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
            return (int) ((x5i.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = pjf.a;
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
                                        h58.d();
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
                            h58.d();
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
                                    String str2 = pjf.a;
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
                            return jo7.e(new af1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            une.b(loa.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return pf3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(sc0 sc0Var) {
        if (this.V.equals(sc0Var)) {
            return;
        }
        sc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = sc0Var;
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
        a7i.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) pjf.s(((o20) this.p.e).b, pjf.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    xh2 xh2Var = this.p;
                    int i5 = ((o20) xh2Var.e).a;
                    int i6 = xh2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = pjf.i(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            i4 = pjf.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                une.a();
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
                                            une.a();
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

    public final void C(xk8 xk8Var) {
        if (E()) {
            this.x = xk8Var;
            x();
            return;
        }
        xk8 xk8Var2 = new xk8(pjf.i(xk8Var.a, 0.1f, 8.0f), pjf.i(xk8Var.b, 0.1f, 8.0f));
        this.x = xk8Var2;
        cb3 cb3Var = new cb3(xk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = cb3Var;
        } else {
            this.w = cb3Var;
        }
    }

    public final void D(long j) {
        long j2;
        xh2 xh2Var = this.p;
        this.q = (g40) xh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((zye) xh2Var.g) != zye.a && xh2Var.h != null) {
                wye wyeVar = new wye();
                xh2 xh2Var2 = this.p;
                ((zye) xh2Var2.g).g(xh2Var2.h, wyeVar);
                j2 += wyeVar.e;
            }
        }
        g40 g40Var = this.q;
        i40 i40Var = new i40((byte) 0);
        xh2 xh2Var3 = this.p;
        i40Var.b = (zye) xh2Var3.g;
        i40Var.c = xh2Var3.h;
        i40Var.a = j2;
        g40Var.b(i40Var.a());
    }

    public final boolean E() {
        xh2 xh2Var = this.p;
        return xh2Var != null && ((o20) xh2Var.e).j;
    }

    public final void a(long j) {
        xk8 xk8Var;
        boolean E = E();
        boolean z = false;
        oh2 oh2Var = this.b;
        if (E) {
            xk8Var = xk8.d;
        } else {
            if (this.Y || !this.p.d()) {
                xk8Var = xk8.d;
            } else {
                int i = ((qq4) this.p.c).Q;
                xk8Var = this.x;
                lra lraVar = (lra) oh2Var.d;
                float f = xk8Var.a;
                a7i.f(f > 0.0f);
                if (lraVar.d != f) {
                    lraVar.d = f;
                    lraVar.j = true;
                }
                float f2 = xk8Var.b;
                a7i.f(f2 > 0.0f);
                if (lraVar.e != f2) {
                    lraVar.e = f2;
                    lraVar.j = true;
                }
            }
            this.x = xk8Var;
        }
        xk8 xk8Var2 = xk8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((qq4) this.p.c).Q;
            z = this.y;
            ((xna) oh2Var.c).j = z;
        }
        this.y = z;
        this.h.add(new cb3(xk8Var2, Math.max(0L, j), pjf.e0(((o20) this.p.e).b, l())));
        D(j);
        s50 s50Var = this.n;
        if (s50Var != null) {
            s50Var.h(this.y);
        }
    }

    public final i60 b(o20 o20Var) {
        try {
            return ((k60) this.r).a(o20Var);
        } catch (m20 e) {
            r50 r50Var = new r50(o20Var.b, o20Var.c, o20Var.a, o20Var.f, (qq4) this.p.c, o20Var.e, e);
            s50 s50Var = this.n;
            if (s50Var == null) {
                throw r50Var;
            }
            s50Var.V0(r50Var);
            throw r50Var;
        }
    }

    public final void c(p50 p50Var) {
        int i;
        int i2;
        g40 g40Var;
        qq4 qq4Var;
        if (this.s == null && this.a != null) {
            ab3 ab3Var = new ab3(this);
            this.s = ab3Var;
            k60 k60Var = (k60) this.r;
            k60Var.f();
            pb6 pb6Var = k60Var.e;
            if (pb6Var == null) {
                pb6Var = new pb6(Thread.currentThread());
                k60Var.e = pb6Var;
            }
            pb6Var.a(ab3Var);
        }
        qq4 qq4Var2 = p50Var.a;
        String str = qq4Var2.t;
        int i3 = qq4Var2.N;
        int i4 = qq4Var2.Q;
        if ("audio/raw".equals(str)) {
            a7i.f(pjf.P(i4));
            int w = pjf.w(i4) * i3;
            tr5 tr5Var = new tr5(4);
            tr5Var.d(this.g);
            tr5Var.c(this.e);
            tr5Var.f((l40[]) this.b.b);
            g40 g40Var2 = new g40(tr5Var.g());
            if (g40Var2.equals(this.q)) {
                g40Var2 = this.q;
            }
            int i5 = qq4Var2.R;
            int i6 = qq4Var2.S;
            fdf fdfVar = this.d;
            fdfVar.i = i5;
            fdfVar.j = i6;
            this.c.i = p50Var.b;
            try {
                h40 a = g40Var2.a(new h40(qq4Var2));
                int i7 = a.b;
                int i8 = a.c;
                pq4 a2 = qq4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? qq4Var2.O : -1;
                qq4 qq4Var3 = new qq4(a2);
                int w2 = pjf.w(i8) * i7;
                i = w;
                i2 = w2;
                g40Var = g40Var2;
                qq4Var = qq4Var3;
            } catch (k40 e) {
                throw new q50(e, qq4Var2);
            }
        } else {
            mp4 mp4Var = vr5.b;
            i = -1;
            i2 = -1;
            g40Var = new g40(wd9.e);
            qq4Var = qq4Var2;
        }
        k20 i9 = i(qq4Var);
        qq4 qq4Var4 = (qq4) i9.a;
        try {
            o20 c = ((k60) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new q50(qq4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new q50(qq4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            zye zyeVar = p50Var.c;
            k37 k37Var = p50Var.d;
            xh2 xh2Var = new xh2(qq4Var2, qq4Var, i, i2, c, g40Var, zyeVar, k37Var != null ? k37Var.a : null);
            if (p()) {
                this.o = xh2Var;
            } else {
                this.p = xh2Var;
            }
        } catch (j20 e2) {
            throw new q50(e2, qq4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        s50 s50Var;
        s50 s50Var2;
        boolean z;
        yz0 yz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) yz0Var.c) != null) {
            ((k60) ((db3) yz0Var.d).r).getClass();
            synchronized (i60.s) {
                z = i60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < yz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            yz0Var.c = null;
            yz0Var.a = -9223372036854775807L;
            yz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (s50Var2 = this.n) != null && !g && !this.b0) {
                    s50Var2.I();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            xh2 xh2Var = this.p;
            if (g) {
                if (!xh2Var.d()) {
                    a7i.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (xh2Var.d() || remaining2 <= 0) {
                return;
            }
            a7i.q(this.E > 0);
            long g0 = pjf.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (i20 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((o20) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                u50 u50Var = new u50(e.a, (qq4) this.p.c, r2);
                s50Var = this.n;
                if (s50Var != null) {
                    s50Var.V0(u50Var);
                }
                if (!z2) {
                    throw u50Var;
                }
                yz0Var.b(u50Var);
                return;
            }
            r2 = false;
            u50 u50Var2 = new u50(e.a, (qq4) this.p.c, r2);
            s50Var = this.n;
            if (s50Var != null) {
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
        d60 d60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new cb3(this.x, 0L, 0L);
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
            xh2 xh2Var = this.o;
            if (xh2Var != null) {
                this.p = xh2Var;
                this.o = null;
            }
            i60 i60Var = this.t;
            if (i60Var.e.d.getPlayState() == 3) {
                i60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && i60Var.c()) {
                h60 h60Var = i60Var.h;
                h60Var.getClass();
                h60Var.a();
            }
            if (i >= 24 && (d60Var = i60Var.d) != null) {
                d60Var.b();
                i60Var.d = null;
            }
            AudioTrack audioTrack = i60Var.a;
            pb6 pb6Var = i60Var.i;
            Handler r = pjf.r(null);
            synchronized (i60.s) {
                ScheduledExecutorService scheduledExecutorService = i60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new yr2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    i60.t = scheduledExecutorService;
                }
                i60.u++;
                scheduledExecutorService.schedule(new ft6((Object) audioTrack, (Object) r, (Object) pb6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        yz0 yz0Var = this.l;
        yz0Var.c = null;
        yz0Var.a = -9223372036854775807L;
        yz0Var.b = -9223372036854775807L;
        yz0 yz0Var2 = this.k;
        yz0Var2.c = null;
        yz0Var2.a = -9223372036854775807L;
        yz0Var2.b = -9223372036854775807L;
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
            return pjf.e0(((o20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = lwh.b(((o20) this.p.e).a);
        a7i.q(b != -2147483647);
        return pjf.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), pjf.e0(((o20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((cb3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (cb3) arrayDeque.remove();
        }
        cb3 cb3Var = this.w;
        long j2 = min - cb3Var.c;
        long F = pjf.F(j2, cb3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        oh2 oh2Var = this.b;
        if (isEmpty) {
            lra lraVar = (lra) oh2Var.d;
            if (lraVar.isActive()) {
                if (lraVar.o >= 1024) {
                    long j3 = lraVar.n;
                    lraVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = lraVar.i.a;
                    int i2 = lraVar.h.a;
                    long j4 = lraVar.o;
                    j2 = i == i2 ? pjf.g0(j2, o, j4, RoundingMode.DOWN) : pjf.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (lraVar.d * j2);
                }
            }
            cb3 cb3Var2 = this.w;
            j = cb3Var2.b + j2;
            cb3Var2.d = j2 - F;
        } else {
            cb3 cb3Var3 = this.w;
            j = cb3Var3.b + F + cb3Var3.d;
        }
        long j5 = ((xna) oh2Var.c).l;
        long e0 = pjf.e0(((o20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = pjf.e0(((o20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new p92(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final k20 i(qq4 qq4Var) {
        k20 k20Var = new k20();
        k20Var.a = qq4Var;
        k20Var.b = i10.i;
        k20Var.e = 0;
        k20Var.f = -1;
        k20Var.b = this.u;
        k20Var.d = this.i != 0;
        k20Var.c = this.W;
        k20Var.e = this.T;
        k20Var.g = this.Y;
        k20Var.f = this.X;
        k20 k20Var2 = new k20();
        k20Var2.a = (qq4) k20Var.a;
        k20Var2.b = (i10) k20Var.b;
        k20Var2.c = (AudioDeviceInfo) k20Var.c;
        k20Var2.d = k20Var.d;
        k20Var2.e = k20Var.e;
        k20Var2.f = k20Var.f;
        k20Var2.g = k20Var.g;
        return k20Var2;
    }

    public final int j(qq4 qq4Var) {
        boolean z;
        if (!pjf.P(qq4Var.Q) || qq4Var.Q == 2) {
            z = false;
        } else {
            pq4 a = qq4Var.a();
            a.P = 2;
            qq4Var = new qq4(a);
            z = true;
        }
        byte b = ((k60) this.r).b(i(qq4Var)).d;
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
        a7i.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    o20 o20Var = (o20) this.p.e;
                    i((qq4) this.o.d);
                    if (!((o20) this.o.e).equals(o20Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                i60 i60Var = this.t;
                if (i60Var != null && i60Var.c() && ((o20) this.p.e).k) {
                    this.t.e();
                    i60 i60Var2 = this.t;
                    qq4 qq4Var = (qq4) this.p.c;
                    i60Var2.d(qq4Var.R, qq4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        yz0 yz0Var = this.k;
        if (!p) {
            try {
            } catch (r50 e) {
                if (e.a) {
                    throw e;
                }
                yz0Var.b(e);
                return false;
            }
        }
        yz0Var.c = null;
        yz0Var.a = -9223372036854775807L;
        yz0Var.b = -9223372036854775807L;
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
            a7i.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((o20) this.p.e).a, byteBuffer);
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
                xh2 xh2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = pjf.e0(((qq4) xh2Var.c).P, (xh2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    s50 s50Var = this.n;
                    if (s50Var != null) {
                        StringBuilder o = qp8.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        s50Var.V0(new t50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        s50 s50Var2 = this.n;
                        if (s50Var2 != null && j4 != 0) {
                            s50Var2.l1();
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
        i60 i60Var3 = this.t;
        l60 l60Var = i60Var3.e;
        long b = i60Var3.b();
        if (l60Var.v != j2 && b > 0) {
            l60Var.b.getClass();
            if (SystemClock.elapsedRealtime() - l60Var.v >= 200) {
                log.g("DefaultAudioSink", "Resetting stalled audio output");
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
        i60 i60Var = this.t;
        i60Var.getClass();
        return l > pjf.s(i60Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        i60 i60Var;
        boolean z;
        yz0 yz0Var = this.k;
        if (((Exception) yz0Var.c) != null) {
            ((k60) ((db3) yz0Var.d).r).getClass();
            synchronized (i60.s) {
                z = i60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < yz0Var.b) {
                return false;
            }
        }
        try {
            i60Var = b((o20) this.p.e);
        } catch (r50 e) {
            o20 o20Var = (o20) this.p.e;
            int i = o20Var.f;
            boolean P = pjf.P(o20Var.a);
            xh2 xh2Var = this.p;
            if (P) {
                b = ((o20) xh2Var.e).b * xh2Var.b;
            } else {
                int i2 = ((qq4) xh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = lwh.b(((o20) xh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            o20 o20Var2 = (o20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(o20Var2.b, o20Var2.c, o20Var2.a));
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
                n20 a = ((o20) this.p.e).a();
                a.f = i;
                o20 o20Var3 = new o20(a);
                try {
                    i60 b2 = b(o20Var3);
                    this.p = this.p.c(o20Var3);
                    i60Var = b2;
                } catch (r50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((o20) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = i60Var;
        bb3 bb3Var = new bb3(this, (o20) this.p.e);
        this.j = bb3Var;
        i60Var.i.a(bb3Var);
        if (this.t.c()) {
            xh2 xh2Var2 = this.p;
            if (((o20) xh2Var2.e).k) {
                i60 i60Var2 = this.t;
                qq4 qq4Var = (qq4) xh2Var2.c;
                i60Var2.d(qq4Var.R, qq4Var.S);
            }
        }
        sl8 sl8Var = this.m;
        if (sl8Var != null) {
            this.t.f(sl8Var);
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
        s50 s50Var = this.n;
        if (s50Var != null) {
            Object obj = this.p.e;
            s50Var.A0(new ojh((byte) 14));
            if (z2) {
                this.U = true;
                xh2 xh2Var3 = this.p;
                n20 a2 = ((o20) xh2Var3.e).a();
                a2.h = this.T;
                this.p = xh2Var3.c(new o20(a2));
                xh2 xh2Var4 = this.o;
                if (xh2Var4 != null) {
                    n20 a3 = ((o20) xh2Var4.e).a();
                    a3.h = this.T;
                    this.o = xh2Var4.c(new o20(a3));
                }
                this.n.d(this.T);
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
            i60 i60Var = this.t;
            l60 l60Var = i60Var.e;
            l60Var.e();
            if (l60Var.u == -9223372036854775807L) {
                l60Var.h.a(0);
            }
            l60Var.w = l60Var.a();
            if (!i60Var.j || i60Var.c()) {
                i60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            i60 i60Var = this.t;
            l60 l60Var = i60Var.e;
            if (l60Var.u != -9223372036854775807L) {
                l60Var.b.getClass();
                l60Var.u = pjf.X(SystemClock.elapsedRealtime());
            }
            l60Var.j = pjf.e0(l60Var.e, l60Var.a());
            l60Var.h.a(0);
            if (!i60Var.j || i60Var.c()) {
                i60Var.a.play();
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
        i60 i60Var = this.t;
        if (i60Var.j) {
            return;
        }
        i60Var.j = true;
        l60 l60Var = i60Var.e;
        long b = i60Var.b();
        l60Var.w = l60Var.a();
        l60Var.b.getClass();
        l60Var.u = pjf.X(SystemClock.elapsedRealtime());
        l60Var.x = b;
        i60Var.a.stop();
        i60Var.o = 0;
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
        xh2 xh2Var = this.p;
        if (xh2Var != null) {
            xh2 xh2Var2 = this.o;
            if (xh2Var2 != null) {
                this.p = xh2Var2;
                this.o = null;
                xh2Var = xh2Var2;
            }
            try {
                this.p = this.p.c(((k60) this.r).c(i((qq4) xh2Var.d)));
            } catch (j20 e) {
                qba.p(new q50(e, (qq4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mp4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((l40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        g40 g40Var = this.q;
        if (g40Var != null) {
            g40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            i60 i60Var = this.t;
            xk8 xk8Var = this.x;
            AudioTrack audioTrack = i60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(pjf.i(xk8Var.a, 0.1f, 8.0f)).setPitch(pjf.i(xk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                log.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            l60 l60Var = i60Var.e;
            l60Var.i = audioTrack.getPlaybackParams().getSpeed();
            l60Var.h.a(0);
            l60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new xk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(p20 p20Var) {
        if (p20Var.equals(this.r)) {
            return;
        }
        ((k60) this.r).d();
        this.r = p20Var;
        ab3 ab3Var = this.s;
        if (ab3Var != null) {
            k60 k60Var = (k60) p20Var;
            k60Var.f();
            pb6 pb6Var = k60Var.e;
            if (pb6Var == null) {
                pb6Var = new pb6(Thread.currentThread());
                k60Var.e = pb6Var;
            }
            pb6Var.a(ab3Var);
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
