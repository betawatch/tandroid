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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rc3 implements a60 {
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
    public final bl2 b;
    public boolean b0;
    public final yj1 c;
    public long c0;
    public final h1f d;
    public long d0;
    public final hoe e;
    public Handler e0;
    public final hoe f;
    public final oh9 g;
    public final ArrayDeque h;
    public byte i;
    public pc3 j;
    public final j01 k;
    public final j01 l;
    public uo8 m;
    public x50 n;
    public ij2 o;
    public ij2 p;
    public l40 q;
    public u20 r;
    public oc3 s;
    public n60 t;
    public n10 u;
    public qc3 v;
    public qc3 w;
    public zn8 x;
    public boolean y;
    public long z;

    public rc3(d50 d50Var) {
        int deviceId;
        Context context = (Context) d50Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = n10.i;
        this.b = (bl2) d50Var.d;
        this.i = (byte) 0;
        this.r = (p60) d50Var.f;
        yj1 yj1Var = new yj1();
        this.c = yj1Var;
        h1f h1fVar = new h1f();
        h1fVar.m = t7f.b;
        this.d = h1fVar;
        this.e = new hoe((byte) 1);
        this.f = new hoe((byte) 0);
        this.g = dv5.v(h1fVar, yj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new xc0();
        zn8 zn8Var = zn8.d;
        this.w = new qc3(zn8Var, 0L, 0L);
        this.x = zn8Var;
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
            return (int) ((wth.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = t7f.a;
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
                                        q78.d();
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
                            q78.d();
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
                                    String str2 = t7f.a;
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
                            return kr7.e(new of1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            vce.b(emb.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return fh3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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
        evh.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) t7f.s(((t20) this.p.e).b, t7f.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    ij2 ij2Var = this.p;
                    int i5 = ((t20) ij2Var.e).a;
                    int i6 = ij2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = t7f.i(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            i4 = t7f.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                vce.a();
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
                                            vce.a();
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

    public final void C(zn8 zn8Var) {
        if (E()) {
            this.x = zn8Var;
            x();
            return;
        }
        zn8 zn8Var2 = new zn8(t7f.i(zn8Var.a, 0.1f, 8.0f), t7f.i(zn8Var.b, 0.1f, 8.0f));
        this.x = zn8Var2;
        qc3 qc3Var = new qc3(zn8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = qc3Var;
        } else {
            this.w = qc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ij2 ij2Var = this.p;
        this.q = (l40) ij2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((cne) ij2Var.g) != cne.a && ij2Var.h != null) {
                zme zmeVar = new zme();
                ij2 ij2Var2 = this.p;
                ((cne) ij2Var2.g).g(ij2Var2.h, zmeVar);
                j2 += zmeVar.e;
            }
        }
        l40 l40Var = this.q;
        n40 n40Var = new n40((byte) 0);
        ij2 ij2Var3 = this.p;
        n40Var.b = (cne) ij2Var3.g;
        n40Var.c = ij2Var3.h;
        n40Var.a = j2;
        l40Var.b(n40Var.a());
    }

    public final boolean E() {
        ij2 ij2Var = this.p;
        return ij2Var != null && ((t20) ij2Var.e).j;
    }

    public final void a(long j) {
        zn8 zn8Var;
        boolean E = E();
        boolean z = false;
        bl2 bl2Var = this.b;
        if (E) {
            zn8Var = zn8.d;
        } else {
            if (this.Y || !this.p.d()) {
                zn8Var = zn8.d;
            } else {
                int i = ((dt4) this.p.c).Q;
                zn8Var = this.x;
                iwa iwaVar = (iwa) bl2Var.d;
                float f = zn8Var.a;
                evh.f(f > 0.0f);
                if (iwaVar.d != f) {
                    iwaVar.d = f;
                    iwaVar.j = true;
                }
                float f2 = zn8Var.b;
                evh.f(f2 > 0.0f);
                if (iwaVar.e != f2) {
                    iwaVar.e = f2;
                    iwaVar.j = true;
                }
            }
            this.x = zn8Var;
        }
        zn8 zn8Var2 = zn8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((dt4) this.p.c).Q;
            z = this.y;
            ((vsa) bl2Var.c).j = z;
        }
        this.y = z;
        this.h.add(new qc3(zn8Var2, Math.max(0L, j), t7f.e0(((t20) this.p.e).b, l())));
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
            w50 w50Var = new w50(t20Var.b, t20Var.c, t20Var.a, t20Var.f, (dt4) this.p.c, t20Var.e, e);
            x50 x50Var = this.n;
            if (x50Var == null) {
                throw w50Var;
            }
            x50Var.V(w50Var);
            throw w50Var;
        }
    }

    public final void c(u50 u50Var) {
        int i;
        int i2;
        l40 l40Var;
        dt4 dt4Var;
        if (this.s == null && this.a != null) {
            oc3 oc3Var = new oc3(this);
            this.s = oc3Var;
            p60 p60Var = (p60) this.r;
            p60Var.f();
            ze6 ze6Var = p60Var.e;
            if (ze6Var == null) {
                ze6Var = new ze6(Thread.currentThread());
                p60Var.e = ze6Var;
            }
            ze6Var.a(oc3Var);
        }
        dt4 dt4Var2 = u50Var.a;
        String str = dt4Var2.t;
        int i3 = dt4Var2.N;
        int i4 = dt4Var2.Q;
        if ("audio/raw".equals(str)) {
            evh.f(t7f.P(i4));
            int w = t7f.w(i4) * i3;
            bv5 bv5Var = new bv5(4);
            bv5Var.d(this.g);
            bv5Var.c(this.e);
            bv5Var.f((q40[]) this.b.b);
            l40 l40Var2 = new l40(bv5Var.g());
            if (l40Var2.equals(this.q)) {
                l40Var2 = this.q;
            }
            int i5 = dt4Var2.R;
            int i6 = dt4Var2.S;
            h1f h1fVar = this.d;
            h1fVar.i = i5;
            h1fVar.j = i6;
            this.c.i = u50Var.b;
            try {
                m40 a = l40Var2.a(new m40(dt4Var2));
                int i7 = a.b;
                int i8 = a.c;
                ct4 a2 = dt4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? dt4Var2.O : -1;
                dt4 dt4Var3 = new dt4(a2);
                int w2 = t7f.w(i8) * i7;
                i = w;
                i2 = w2;
                l40Var = l40Var2;
                dt4Var = dt4Var3;
            } catch (p40 e) {
                throw new v50(e, dt4Var2);
            }
        } else {
            xr4 xr4Var = dv5.b;
            i = -1;
            i2 = -1;
            l40Var = new l40(oh9.e);
            dt4Var = dt4Var2;
        }
        p20 i9 = i(dt4Var);
        dt4 dt4Var4 = (dt4) i9.a;
        try {
            t20 c = ((p60) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new v50(dt4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new v50(dt4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            cne cneVar = u50Var.c;
            a67 a67Var = u50Var.d;
            ij2 ij2Var = new ij2(dt4Var2, dt4Var, i, i2, c, l40Var, cneVar, a67Var != null ? a67Var.a : null);
            if (p()) {
                this.o = ij2Var;
            } else {
                this.p = ij2Var;
            }
        } catch (o20 e2) {
            throw new v50(e2, dt4Var2);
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
            ((p60) ((rc3) j01Var.d).r).getClass();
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
            ij2 ij2Var = this.p;
            if (g) {
                if (!ij2Var.d()) {
                    evh.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (ij2Var.d() || remaining2 <= 0) {
                return;
            }
            evh.q(this.E > 0);
            long g0 = t7f.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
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
                z50 z50Var = new z50(e.a, (dt4) this.p.c, r2);
                x50Var = this.n;
                if (x50Var != null) {
                    x50Var.V(z50Var);
                }
                if (!z2) {
                    throw z50Var;
                }
                j01Var.b(z50Var);
                return;
            }
            r2 = false;
            z50 z50Var2 = new z50(e.a, (dt4) this.p.c, r2);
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
            this.w = new qc3(this.x, 0L, 0L);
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
            ij2 ij2Var = this.o;
            if (ij2Var != null) {
                this.p = ij2Var;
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
            ze6 ze6Var = n60Var.i;
            Handler r = t7f.r(null);
            synchronized (n60.s) {
                ScheduledExecutorService scheduledExecutorService = n60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new nt2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    n60.t = scheduledExecutorService;
                }
                n60.u++;
                scheduledExecutorService.schedule(new jy6((Object) audioTrack, (Object) r, (Object) ze6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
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
            return t7f.e0(((t20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = pkh.b(((t20) this.p.e).a);
        evh.q(b != -2147483647);
        return t7f.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), t7f.e0(((t20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((qc3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (qc3) arrayDeque.remove();
        }
        qc3 qc3Var = this.w;
        long j2 = min - qc3Var.c;
        long F = t7f.F(j2, qc3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        bl2 bl2Var = this.b;
        if (isEmpty) {
            iwa iwaVar = (iwa) bl2Var.d;
            if (iwaVar.isActive()) {
                if (iwaVar.o >= 1024) {
                    long j3 = iwaVar.n;
                    iwaVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = iwaVar.i.a;
                    int i2 = iwaVar.h.a;
                    long j4 = iwaVar.o;
                    j2 = i == i2 ? t7f.g0(j2, o, j4, RoundingMode.DOWN) : t7f.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (iwaVar.d * j2);
                }
            }
            qc3 qc3Var2 = this.w;
            j = qc3Var2.b + j2;
            qc3Var2.d = j2 - F;
        } else {
            qc3 qc3Var3 = this.w;
            j = qc3Var3.b + F + qc3Var3.d;
        }
        long j5 = ((vsa) bl2Var.c).l;
        long e0 = t7f.e0(((t20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = t7f.e0(((t20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new va2(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final p20 i(dt4 dt4Var) {
        p20 p20Var = new p20();
        p20Var.a = dt4Var;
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
        p20Var2.a = (dt4) p20Var.a;
        p20Var2.b = (n10) p20Var.b;
        p20Var2.c = (AudioDeviceInfo) p20Var.c;
        p20Var2.d = p20Var.d;
        p20Var2.e = p20Var.e;
        p20Var2.f = p20Var.f;
        p20Var2.g = p20Var.g;
        return p20Var2;
    }

    public final int j(dt4 dt4Var) {
        boolean z;
        if (!t7f.P(dt4Var.Q) || dt4Var.Q == 2) {
            z = false;
        } else {
            ct4 a = dt4Var.a();
            a.P = 2;
            dt4Var = new dt4(a);
            z = true;
        }
        byte b = ((p60) this.r).b(i(dt4Var)).d;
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
        evh.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    t20 t20Var = (t20) this.p.e;
                    i((dt4) this.o.d);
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
                    dt4 dt4Var = (dt4) this.p.c;
                    n60Var2.d(dt4Var.R, dt4Var.S);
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
            evh.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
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
                ij2 ij2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = t7f.e0(((dt4) ij2Var.c).P, (ij2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    x50 x50Var = this.n;
                    if (x50Var != null) {
                        StringBuilder o = vs8.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        x50Var.V(new y50(o.toString()));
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
                cdg.g("DefaultAudioSink", "Resetting stalled audio output");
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
        return l > t7f.s(n60Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        n60 n60Var;
        boolean z;
        j01 j01Var = this.k;
        if (((Exception) j01Var.c) != null) {
            ((p60) ((rc3) j01Var.d).r).getClass();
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
            boolean P = t7f.P(t20Var.a);
            ij2 ij2Var = this.p;
            if (P) {
                b = ((t20) ij2Var.e).b * ij2Var.b;
            } else {
                int i2 = ((dt4) ij2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = pkh.b(((t20) ij2Var.e).a);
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
        pc3 pc3Var = new pc3(this, (t20) this.p.e);
        this.j = pc3Var;
        n60Var.i.a(pc3Var);
        if (this.t.c()) {
            ij2 ij2Var2 = this.p;
            if (((t20) ij2Var2.e).k) {
                n60 n60Var2 = this.t;
                dt4 dt4Var = (dt4) ij2Var2.c;
                n60Var2.d(dt4Var.R, dt4Var.S);
            }
        }
        uo8 uo8Var = this.m;
        if (uo8Var != null) {
            this.t.f(uo8Var);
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
            x50Var.M(new g8h());
            if (z2) {
                this.U = true;
                ij2 ij2Var3 = this.p;
                s20 a2 = ((t20) ij2Var3.e).a();
                a2.h = this.T;
                this.p = ij2Var3.c(new t20(a2));
                ij2 ij2Var4 = this.o;
                if (ij2Var4 != null) {
                    s20 a3 = ((t20) ij2Var4.e).a();
                    a3.h = this.T;
                    this.o = ij2Var4.c(new t20(a3));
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
                q60Var.u = t7f.X(SystemClock.elapsedRealtime());
            }
            q60Var.j = t7f.e0(q60Var.e, q60Var.a());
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
        q60Var.u = t7f.X(SystemClock.elapsedRealtime());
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
        ij2 ij2Var = this.p;
        if (ij2Var != null) {
            ij2 ij2Var2 = this.o;
            if (ij2Var2 != null) {
                this.p = ij2Var2;
                this.o = null;
                ij2Var = ij2Var2;
            }
            try {
                this.p = this.p.c(((p60) this.r).c(i((dt4) ij2Var.d)));
            } catch (o20 e) {
                t6a.q(new v50(e, (dt4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        xr4 listIterator = this.g.listIterator(0);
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
            zn8 zn8Var = this.x;
            AudioTrack audioTrack = n60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(t7f.i(zn8Var.a, 0.1f, 8.0f)).setPitch(t7f.i(zn8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                cdg.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            q60 q60Var = n60Var.e;
            q60Var.i = audioTrack.getPlaybackParams().getSpeed();
            q60Var.h.a(0);
            q60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new zn8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(u20 u20Var) {
        if (u20Var.equals(this.r)) {
            return;
        }
        ((p60) this.r).d();
        this.r = u20Var;
        oc3 oc3Var = this.s;
        if (oc3Var != null) {
            p60 p60Var = (p60) u20Var;
            p60Var.f();
            ze6 ze6Var = p60Var.e;
            if (ze6Var == null) {
                ze6Var = new ze6(Thread.currentThread());
                p60Var.e = ze6Var;
            }
            ze6Var.a(oc3Var);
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
