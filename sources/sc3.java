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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sc3 implements a60 {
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
    public xc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final cl2 b;
    public boolean b0;
    public final zj1 c;
    public long c0;
    public final z4f d;
    public long d0;
    public final ire e;
    public Handler e0;
    public final ire f;
    public final gj9 g;
    public final ArrayDeque h;
    public byte i;
    public qc3 j;
    public final j01 k;
    public final j01 l;
    public mq8 m;
    public x50 n;
    public jj2 o;
    public jj2 p;
    public l40 q;
    public u20 r;
    public pc3 s;
    public n60 t;
    public n10 u;
    public rc3 v;
    public rc3 w;
    public rp8 x;
    public boolean y;
    public long z;

    public sc3(d50 d50Var) {
        int deviceId;
        Context context = (Context) d50Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = n10.i;
        this.b = (cl2) d50Var.d;
        this.i = (byte) 0;
        this.r = (p60) d50Var.f;
        zj1 zj1Var = new zj1();
        this.c = zj1Var;
        z4f z4fVar = new z4f();
        z4fVar.m = lbf.b;
        this.d = z4fVar;
        this.e = new ire((byte) 1);
        this.f = new ire((byte) 0);
        this.g = fv5.v(z4fVar, zj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new xc0();
        rp8 rp8Var = rp8.d;
        this.w = new rc3(rp8Var, 0L, 0L);
        this.x = rp8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new j01(this);
        this.l = new j01(this);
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
            return (int) ((pxh.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = lbf.a;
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
                                        s98.d();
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
                            s98.d();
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
                                    String str2 = lbf.a;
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
                            return ps7.e(new pf1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            rfe.b(mob.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return gh3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(xc0 xc0Var) {
        if (this.V.equals(xc0Var)) {
            return;
        }
        xc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = xc0Var;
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
        wyh.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) lbf.s(((t20) this.p.e).b, lbf.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    jj2 jj2Var = this.p;
                    int i5 = ((t20) jj2Var.e).a;
                    int i6 = jj2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = lbf.i(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            i4 = lbf.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                rfe.a();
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
                                            rfe.a();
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

    public final void C(rp8 rp8Var) {
        if (E()) {
            this.x = rp8Var;
            x();
            return;
        }
        rp8 rp8Var2 = new rp8(lbf.i(rp8Var.a, 0.1f, 8.0f), lbf.i(rp8Var.b, 0.1f, 8.0f));
        this.x = rp8Var2;
        rc3 rc3Var = new rc3(rp8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = rc3Var;
        } else {
            this.w = rc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        jj2 jj2Var = this.p;
        this.q = (l40) jj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((dqe) jj2Var.g) != dqe.a && jj2Var.h != null) {
                aqe aqeVar = new aqe();
                jj2 jj2Var2 = this.p;
                ((dqe) jj2Var2.g).g(jj2Var2.h, aqeVar);
                j2 += aqeVar.e;
            }
        }
        l40 l40Var = this.q;
        n40 n40Var = new n40((byte) 0);
        jj2 jj2Var3 = this.p;
        n40Var.b = (dqe) jj2Var3.g;
        n40Var.c = jj2Var3.h;
        n40Var.a = j2;
        l40Var.b(n40Var.a());
    }

    public final boolean E() {
        jj2 jj2Var = this.p;
        return jj2Var != null && ((t20) jj2Var.e).j;
    }

    public final void a(long j) {
        rp8 rp8Var;
        boolean E = E();
        boolean z = false;
        cl2 cl2Var = this.b;
        if (E) {
            rp8Var = rp8.d;
        } else {
            if (this.Y || !this.p.d()) {
                rp8Var = rp8.d;
            } else {
                int i = ((et4) this.p.c).Q;
                rp8Var = this.x;
                dya dyaVar = (dya) cl2Var.d;
                float f = rp8Var.a;
                wyh.f(f > 0.0f);
                if (dyaVar.d != f) {
                    dyaVar.d = f;
                    dyaVar.j = true;
                }
                float f2 = rp8Var.b;
                wyh.f(f2 > 0.0f);
                if (dyaVar.e != f2) {
                    dyaVar.e = f2;
                    dyaVar.j = true;
                }
            }
            this.x = rp8Var;
        }
        rp8 rp8Var2 = rp8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((et4) this.p.c).Q;
            z = this.y;
            ((oua) cl2Var.c).j = z;
        }
        this.y = z;
        this.h.add(new rc3(rp8Var2, Math.max(0L, j), lbf.e0(((t20) this.p.e).b, l())));
        D(j);
        x50 x50Var = this.n;
        if (x50Var != null) {
            x50Var.h(this.y);
        }
    }

    public final n60 b(t20 t20Var) {
        try {
            return ((p60) this.r).a(t20Var);
        } catch (r20 e) {
            w50 w50Var = new w50(t20Var.b, t20Var.c, t20Var.a, t20Var.f, (et4) this.p.c, t20Var.e, e);
            x50 x50Var = this.n;
            if (x50Var == null) {
                throw w50Var;
            }
            x50Var.W(w50Var);
            throw w50Var;
        }
    }

    public final void c(u50 u50Var) {
        int i;
        int i2;
        l40 l40Var;
        et4 et4Var;
        if (this.s == null && this.a != null) {
            pc3 pc3Var = new pc3(this);
            this.s = pc3Var;
            p60 p60Var = (p60) this.r;
            p60Var.f();
            df6 df6Var = p60Var.e;
            if (df6Var == null) {
                df6Var = new df6(Thread.currentThread());
                p60Var.e = df6Var;
            }
            df6Var.a(pc3Var);
        }
        et4 et4Var2 = u50Var.a;
        String str = et4Var2.t;
        int i3 = et4Var2.N;
        int i4 = et4Var2.Q;
        if ("audio/raw".equals(str)) {
            wyh.f(lbf.P(i4));
            int w = lbf.w(i4) * i3;
            dv5 dv5Var = new dv5(4);
            dv5Var.d(this.g);
            dv5Var.c(this.e);
            dv5Var.f((q40[]) this.b.b);
            l40 l40Var2 = new l40(dv5Var.g());
            if (l40Var2.equals(this.q)) {
                l40Var2 = this.q;
            }
            int i5 = et4Var2.R;
            int i6 = et4Var2.S;
            z4f z4fVar = this.d;
            z4fVar.i = i5;
            z4fVar.j = i6;
            this.c.i = u50Var.b;
            try {
                m40 a = l40Var2.a(new m40(et4Var2));
                int i7 = a.b;
                int i8 = a.c;
                dt4 a2 = et4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? et4Var2.O : -1;
                et4 et4Var3 = new et4(a2);
                int w2 = lbf.w(i8) * i7;
                i = w;
                i2 = w2;
                l40Var = l40Var2;
                et4Var = et4Var3;
            } catch (p40 e) {
                throw new v50(e, et4Var2);
            }
        } else {
            yr4 yr4Var = fv5.b;
            i = -1;
            i2 = -1;
            l40Var = new l40(gj9.e);
            et4Var = et4Var2;
        }
        p20 i9 = i(et4Var);
        et4 et4Var4 = (et4) i9.a;
        try {
            t20 c = ((p60) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new v50(et4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new v50(et4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            dqe dqeVar = u50Var.c;
            h77 h77Var = u50Var.d;
            jj2 jj2Var = new jj2(et4Var2, et4Var, i, i2, c, l40Var, dqeVar, h77Var != null ? h77Var.a : null);
            if (p()) {
                this.o = jj2Var;
            } else {
                this.p = jj2Var;
            }
        } catch (o20 e2) {
            throw new v50(e2, et4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        x50 x50Var;
        x50 x50Var2;
        boolean z;
        j01 j01Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) j01Var.c) != null) {
            ((p60) ((sc3) j01Var.d).r).getClass();
            synchronized (n60.s) {
                z = n60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < j01Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            j01Var.c = null;
            j01Var.a = -9223372036854775807L;
            j01Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (x50Var2 = this.n) != null && !g && !this.b0) {
                    x50Var2.w();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            jj2 jj2Var = this.p;
            if (g) {
                if (!jj2Var.d()) {
                    wyh.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (jj2Var.d() || remaining2 <= 0) {
                return;
            }
            wyh.q(this.E > 0);
            long g0 = lbf.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (n20 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((t20) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                z50 z50Var = new z50(e.a, (et4) this.p.c, r2);
                x50Var = this.n;
                if (x50Var != null) {
                    x50Var.W(z50Var);
                }
                if (!z2) {
                    throw z50Var;
                }
                j01Var.b(z50Var);
                return;
            }
            r2 = false;
            z50 z50Var2 = new z50(e.a, (et4) this.p.c, r2);
            x50Var = this.n;
            if (x50Var != null) {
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
        i60 i60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new rc3(this.x, 0L, 0L);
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
            jj2 jj2Var = this.o;
            if (jj2Var != null) {
                this.p = jj2Var;
                this.o = null;
            }
            n60 n60Var = this.t;
            if (n60Var.e.d.getPlayState() == 3) {
                n60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && n60Var.c()) {
                m60 m60Var = n60Var.h;
                m60Var.getClass();
                m60Var.a();
            }
            if (i >= 24 && (i60Var = n60Var.d) != null) {
                i60Var.b();
                n60Var.d = null;
            }
            AudioTrack audioTrack = n60Var.a;
            df6 df6Var = n60Var.i;
            Handler r = lbf.r(null);
            synchronized (n60.s) {
                ScheduledExecutorService scheduledExecutorService = n60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new ot2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    n60.t = scheduledExecutorService;
                }
                n60.u++;
                scheduledExecutorService.schedule(new qz6((Object) audioTrack, (Object) r, (Object) df6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        j01 j01Var = this.l;
        j01Var.c = null;
        j01Var.a = -9223372036854775807L;
        j01Var.b = -9223372036854775807L;
        j01 j01Var2 = this.k;
        j01Var2.c = null;
        j01Var2.a = -9223372036854775807L;
        j01Var2.b = -9223372036854775807L;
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
            return lbf.e0(((t20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = eoh.b(((t20) this.p.e).a);
        wyh.q(b != -2147483647);
        return lbf.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), lbf.e0(((t20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((rc3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (rc3) arrayDeque.remove();
        }
        rc3 rc3Var = this.w;
        long j2 = min - rc3Var.c;
        long F = lbf.F(j2, rc3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        cl2 cl2Var = this.b;
        if (isEmpty) {
            dya dyaVar = (dya) cl2Var.d;
            if (dyaVar.isActive()) {
                if (dyaVar.o >= 1024) {
                    long j3 = dyaVar.n;
                    dyaVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = dyaVar.i.a;
                    int i2 = dyaVar.h.a;
                    long j4 = dyaVar.o;
                    j2 = i == i2 ? lbf.g0(j2, o, j4, RoundingMode.DOWN) : lbf.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (dyaVar.d * j2);
                }
            }
            rc3 rc3Var2 = this.w;
            j = rc3Var2.b + j2;
            rc3Var2.d = j2 - F;
        } else {
            rc3 rc3Var3 = this.w;
            j = rc3Var3.b + F + rc3Var3.d;
        }
        long j5 = ((oua) cl2Var.c).l;
        long e0 = lbf.e0(((t20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = lbf.e0(((t20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new wa2(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final p20 i(et4 et4Var) {
        p20 p20Var = new p20();
        p20Var.a = et4Var;
        p20Var.b = n10.i;
        p20Var.e = 0;
        p20Var.f = -1;
        p20Var.b = this.u;
        p20Var.d = this.i != 0;
        p20Var.c = this.W;
        p20Var.e = this.T;
        p20Var.g = this.Y;
        p20Var.f = this.X;
        p20 p20Var2 = new p20();
        p20Var2.a = (et4) p20Var.a;
        p20Var2.b = (n10) p20Var.b;
        p20Var2.c = (AudioDeviceInfo) p20Var.c;
        p20Var2.d = p20Var.d;
        p20Var2.e = p20Var.e;
        p20Var2.f = p20Var.f;
        p20Var2.g = p20Var.g;
        return p20Var2;
    }

    public final int j(et4 et4Var) {
        boolean z;
        if (!lbf.P(et4Var.Q) || et4Var.Q == 2) {
            z = false;
        } else {
            dt4 a = et4Var.a();
            a.P = 2;
            et4Var = new et4(a);
            z = true;
        }
        byte b = ((p60) this.r).b(i(et4Var)).d;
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
        wyh.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    t20 t20Var = (t20) this.p.e;
                    i((et4) this.o.d);
                    if (!((t20) this.o.e).equals(t20Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                n60 n60Var = this.t;
                if (n60Var != null && n60Var.c() && ((t20) this.p.e).k) {
                    this.t.e();
                    n60 n60Var2 = this.t;
                    et4 et4Var = (et4) this.p.c;
                    n60Var2.d(et4Var.R, et4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        j01 j01Var = this.k;
        if (!p) {
            try {
            } catch (w50 e) {
                if (e.a) {
                    throw e;
                }
                j01Var.b(e);
                return false;
            }
        }
        j01Var.c = null;
        j01Var.a = -9223372036854775807L;
        j01Var.b = -9223372036854775807L;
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
            wyh.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((t20) this.p.e).a, byteBuffer);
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
                jj2 jj2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = lbf.e0(((et4) jj2Var.c).P, (jj2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    x50 x50Var = this.n;
                    if (x50Var != null) {
                        StringBuilder o = nu8.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        x50Var.W(new y50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        x50 x50Var2 = this.n;
                        if (x50Var2 != null && j4 != 0) {
                            x50Var2.c0();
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
        n60 n60Var3 = this.t;
        q60 q60Var = n60Var3.e;
        long b = n60Var3.b();
        if (q60Var.v != j2 && b > 0) {
            q60Var.b.getClass();
            if (SystemClock.elapsedRealtime() - q60Var.v >= 200) {
                tgg.g("DefaultAudioSink", "Resetting stalled audio output");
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
        n60 n60Var = this.t;
        n60Var.getClass();
        return l > lbf.s(n60Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        n60 n60Var;
        boolean z;
        j01 j01Var = this.k;
        if (((Exception) j01Var.c) != null) {
            ((p60) ((sc3) j01Var.d).r).getClass();
            synchronized (n60.s) {
                z = n60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < j01Var.b) {
                return false;
            }
        }
        try {
            n60Var = b((t20) this.p.e);
        } catch (w50 e) {
            t20 t20Var = (t20) this.p.e;
            int i = t20Var.f;
            boolean P = lbf.P(t20Var.a);
            jj2 jj2Var = this.p;
            if (P) {
                b = ((t20) jj2Var.e).b * jj2Var.b;
            } else {
                int i2 = ((et4) jj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = eoh.b(((t20) jj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            t20 t20Var2 = (t20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(t20Var2.b, t20Var2.c, t20Var2.a));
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
                s20 a = ((t20) this.p.e).a();
                a.f = i;
                t20 t20Var3 = new t20(a);
                try {
                    n60 b2 = b(t20Var3);
                    this.p = this.p.c(t20Var3);
                    n60Var = b2;
                } catch (w50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((t20) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = n60Var;
        qc3 qc3Var = new qc3(this, (t20) this.p.e);
        this.j = qc3Var;
        n60Var.i.a(qc3Var);
        if (this.t.c()) {
            jj2 jj2Var2 = this.p;
            if (((t20) jj2Var2.e).k) {
                n60 n60Var2 = this.t;
                et4 et4Var = (et4) jj2Var2.c;
                n60Var2.d(et4Var.R, et4Var.S);
            }
        }
        mq8 mq8Var = this.m;
        if (mq8Var != null) {
            this.t.f(mq8Var);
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
        x50 x50Var = this.n;
        if (x50Var != null) {
            Object obj = this.p.e;
            x50Var.M(new ach());
            if (z2) {
                this.U = true;
                jj2 jj2Var3 = this.p;
                s20 a2 = ((t20) jj2Var3.e).a();
                a2.h = this.T;
                this.p = jj2Var3.c(new t20(a2));
                jj2 jj2Var4 = this.o;
                if (jj2Var4 != null) {
                    s20 a3 = ((t20) jj2Var4.e).a();
                    a3.h = this.T;
                    this.o = jj2Var4.c(new t20(a3));
                }
                this.n.c(this.T);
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
            n60 n60Var = this.t;
            q60 q60Var = n60Var.e;
            q60Var.e();
            if (q60Var.u == -9223372036854775807L) {
                q60Var.h.a(0);
            }
            q60Var.w = q60Var.a();
            if (!n60Var.j || n60Var.c()) {
                n60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            n60 n60Var = this.t;
            q60 q60Var = n60Var.e;
            if (q60Var.u != -9223372036854775807L) {
                q60Var.b.getClass();
                q60Var.u = lbf.X(SystemClock.elapsedRealtime());
            }
            q60Var.j = lbf.e0(q60Var.e, q60Var.a());
            q60Var.h.a(0);
            if (!n60Var.j || n60Var.c()) {
                n60Var.a.play();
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
        n60 n60Var = this.t;
        if (n60Var.j) {
            return;
        }
        n60Var.j = true;
        q60 q60Var = n60Var.e;
        long b = n60Var.b();
        q60Var.w = q60Var.a();
        q60Var.b.getClass();
        q60Var.u = lbf.X(SystemClock.elapsedRealtime());
        q60Var.x = b;
        n60Var.a.stop();
        n60Var.o = 0;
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
        jj2 jj2Var = this.p;
        if (jj2Var != null) {
            jj2 jj2Var2 = this.o;
            if (jj2Var2 != null) {
                this.p = jj2Var2;
                this.o = null;
                jj2Var = jj2Var2;
            }
            try {
                this.p = this.p.c(((p60) this.r).c(i((et4) jj2Var.d)));
            } catch (o20 e) {
                xha.p(new v50(e, (et4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        yr4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((q40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        l40 l40Var = this.q;
        if (l40Var != null) {
            l40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            n60 n60Var = this.t;
            rp8 rp8Var = this.x;
            AudioTrack audioTrack = n60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(lbf.i(rp8Var.a, 0.1f, 8.0f)).setPitch(lbf.i(rp8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                tgg.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            q60 q60Var = n60Var.e;
            q60Var.i = audioTrack.getPlaybackParams().getSpeed();
            q60Var.h.a(0);
            q60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new rp8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(u20 u20Var) {
        if (u20Var.equals(this.r)) {
            return;
        }
        ((p60) this.r).d();
        this.r = u20Var;
        pc3 pc3Var = this.s;
        if (pc3Var != null) {
            p60 p60Var = (p60) u20Var;
            p60Var.f();
            df6 df6Var = p60Var.e;
            if (df6Var == null) {
                df6Var = new df6(Thread.currentThread());
                p60Var.e = df6Var;
            }
            df6Var.a(pc3Var);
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
