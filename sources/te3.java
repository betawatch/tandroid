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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class te3 implements r50 {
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
    public pc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final re3 b;
    public boolean b0;
    public final qk1 c;
    public long c0;
    public final fpc d;
    public long d0;
    public final wbc e;
    public Handler e0;
    public final wbc f;
    public final hp9 g;
    public final ArrayDeque h;
    public byte i;
    public qe3 j;
    public final q01 k;
    public final q01 l;
    public wv8 m;
    public o50 n;
    public bl2 o;
    public bl2 p;
    public b40 q;
    public k20 r;
    public pe3 s;
    public e60 t;
    public e10 u;
    public se3 v;
    public se3 w;
    public bv8 x;
    public boolean y;
    public long z;

    public te3(u40 u40Var) {
        int deviceId;
        Context context = (Context) u40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = e10.i;
        this.b = (re3) u40Var.d;
        this.i = (byte) 0;
        this.r = (g60) u40Var.f;
        qk1 qk1Var = new qk1();
        this.c = qk1Var;
        fpc fpcVar = new fpc();
        fpcVar.m = ovc.b;
        this.d = fpcVar;
        this.e = new wbc((byte) 1);
        this.f = new wbc((byte) 0);
        this.g = uz5.v(fpcVar, qk1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new pc0();
        bv8 bv8Var = bv8.d;
        this.w = new se3(bv8Var, 0L, 0L);
        this.x = bv8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new q01(this);
        this.l = new q01(this);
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
            return (int) ((lhf.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = ovc.a;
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
                                        ce8.d();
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
                            ce8.d();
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
                                    String str2 = ovc.a;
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
                            return ix7.e(new eg1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            wzb.b(le9.l(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ej3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(pc0 pc0Var) {
        if (this.V.equals(pc0Var)) {
            return;
        }
        pc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = pc0Var;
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
        nif.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) ovc.s(((j20) this.p.e).b, ovc.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    bl2 bl2Var = this.p;
                    int i5 = ((j20) bl2Var.e).a;
                    int i6 = bl2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = ovc.i(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            i4 = ovc.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                wzb.a();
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
                                            wzb.a();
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

    public final void C(bv8 bv8Var) {
        if (E()) {
            this.x = bv8Var;
            x();
            return;
        }
        bv8 bv8Var2 = new bv8(ovc.i(bv8Var.a, 0.1f, 8.0f), ovc.i(bv8Var.b, 0.1f, 8.0f));
        this.x = bv8Var2;
        se3 se3Var = new se3(bv8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = se3Var;
        } else {
            this.w = se3Var;
        }
    }

    public final void D(long j) {
        long j2;
        bl2 bl2Var = this.p;
        this.q = (b40) bl2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((uac) bl2Var.g) != uac.a && bl2Var.h != null) {
                rac racVar = new rac();
                bl2 bl2Var2 = this.p;
                ((uac) bl2Var2.g).g(bl2Var2.h, racVar);
                j2 += racVar.e;
            }
        }
        b40 b40Var = this.q;
        d40 d40Var = new d40();
        bl2 bl2Var3 = this.p;
        d40Var.b = (uac) bl2Var3.g;
        d40Var.c = bl2Var3.h;
        d40Var.a = j2;
        b40Var.b(d40Var.a());
    }

    public final boolean E() {
        bl2 bl2Var = this.p;
        return bl2Var != null && ((j20) bl2Var.e).j;
    }

    public final void a(long j) {
        bv8 bv8Var;
        boolean E = E();
        boolean z = false;
        re3 re3Var = this.b;
        if (E) {
            bv8Var = bv8.d;
        } else {
            if (this.Y || !this.p.d()) {
                bv8Var = bv8.d;
            } else {
                int i = ((ew4) this.p.c).Q;
                bv8Var = this.x;
                v5b v5bVar = (v5b) re3Var.d;
                float f = bv8Var.a;
                nif.f(f > 0.0f);
                if (v5bVar.d != f) {
                    v5bVar.d = f;
                    v5bVar.j = true;
                }
                float f2 = bv8Var.b;
                nif.f(f2 > 0.0f);
                if (v5bVar.e != f2) {
                    v5bVar.e = f2;
                    v5bVar.j = true;
                }
            }
            this.x = bv8Var;
        }
        bv8 bv8Var2 = bv8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ew4) this.p.c).Q;
            z = this.y;
            ((n2b) re3Var.c).j = z;
        }
        this.y = z;
        this.h.add(new se3(bv8Var2, Math.max(0L, j), ovc.e0(((j20) this.p.e).b, l())));
        D(j);
        o50 o50Var = this.n;
        if (o50Var != null) {
            o50Var.j(this.y);
        }
    }

    public final e60 b(j20 j20Var) {
        try {
            return ((g60) this.r).a(j20Var);
        } catch (h20 e) {
            n50 n50Var = new n50(j20Var.b, j20Var.c, j20Var.a, j20Var.f, (ew4) this.p.c, j20Var.e, e);
            o50 o50Var = this.n;
            if (o50Var == null) {
                throw n50Var;
            }
            o50Var.b0(n50Var);
            throw n50Var;
        }
    }

    public final void c(l50 l50Var) {
        int i;
        int i2;
        b40 b40Var;
        ew4 ew4Var;
        if (this.s == null && this.a != null) {
            pe3 pe3Var = new pe3(this);
            this.s = pe3Var;
            g60 g60Var = (g60) this.r;
            g60Var.f();
            bk6 bk6Var = g60Var.e;
            if (bk6Var == null) {
                bk6Var = new bk6(Thread.currentThread());
                g60Var.e = bk6Var;
            }
            bk6Var.a(pe3Var);
        }
        ew4 ew4Var2 = l50Var.a;
        String str = ew4Var2.t;
        int i3 = ew4Var2.N;
        int i4 = ew4Var2.Q;
        if ("audio/raw".equals(str)) {
            nif.f(ovc.P(i4));
            int w = ovc.w(i4) * i3;
            sz5 sz5Var = new sz5(4);
            sz5Var.d(this.g);
            sz5Var.c(this.e);
            sz5Var.f((g40[]) this.b.b);
            b40 b40Var2 = new b40(sz5Var.g());
            if (b40Var2.equals(this.q)) {
                b40Var2 = this.q;
            }
            int i5 = ew4Var2.R;
            int i6 = ew4Var2.S;
            fpc fpcVar = this.d;
            fpcVar.i = i5;
            fpcVar.j = i6;
            this.c.i = l50Var.b;
            try {
                c40 a = b40Var2.a(new c40(ew4Var2));
                int i7 = a.b;
                int i8 = a.c;
                dw4 a2 = ew4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? ew4Var2.O : -1;
                ew4 ew4Var3 = new ew4(a2);
                int w2 = ovc.w(i8) * i7;
                i = w;
                i2 = w2;
                b40Var = b40Var2;
                ew4Var = ew4Var3;
            } catch (f40 e) {
                throw new m50(e, ew4Var2);
            }
        } else {
            xu4 xu4Var = uz5.b;
            i = -1;
            i2 = -1;
            b40Var = new b40(hp9.e);
            ew4Var = ew4Var2;
        }
        f20 i9 = i(ew4Var);
        ew4 ew4Var4 = (ew4) i9.a;
        try {
            j20 c = ((g60) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new m50(ew4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new m50(ew4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            uac uacVar = l50Var.c;
            sb7 sb7Var = l50Var.d;
            bl2 bl2Var = new bl2(ew4Var2, ew4Var, i, i2, c, b40Var, uacVar, sb7Var != null ? sb7Var.a : null);
            if (p()) {
                this.o = bl2Var;
            } else {
                this.p = bl2Var;
            }
        } catch (e20 e2) {
            throw new m50(e2, ew4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        o50 o50Var;
        o50 o50Var2;
        boolean z;
        q01 q01Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) q01Var.c) != null) {
            ((g60) ((te3) q01Var.d).r).getClass();
            synchronized (e60.s) {
                z = e60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < q01Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            q01Var.c = null;
            q01Var.a = -9223372036854775807L;
            q01Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (o50Var2 = this.n) != null && !g && !this.b0) {
                    o50Var2.C();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            bl2 bl2Var = this.p;
            if (g) {
                if (!bl2Var.d()) {
                    nif.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (bl2Var.d() || remaining2 <= 0) {
                return;
            }
            nif.q(this.E > 0);
            long g0 = ovc.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (d20 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((j20) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                q50 q50Var = new q50(e.a, (ew4) this.p.c, r2);
                o50Var = this.n;
                if (o50Var != null) {
                    o50Var.b0(q50Var);
                }
                if (!z2) {
                    throw q50Var;
                }
                q01Var.b(q50Var);
                return;
            }
            r2 = false;
            q50 q50Var2 = new q50(e.a, (ew4) this.p.c, r2);
            o50Var = this.n;
            if (o50Var != null) {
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
        z50 z50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new se3(this.x, 0L, 0L);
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
            bl2 bl2Var = this.o;
            if (bl2Var != null) {
                this.p = bl2Var;
                this.o = null;
            }
            e60 e60Var = this.t;
            if (e60Var.e.d.getPlayState() == 3) {
                e60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && e60Var.c()) {
                d60 d60Var = e60Var.h;
                d60Var.getClass();
                d60Var.a();
            }
            if (i >= 24 && (z50Var = e60Var.d) != null) {
                z50Var.b();
                e60Var.d = null;
            }
            AudioTrack audioTrack = e60Var.a;
            bk6 bk6Var = e60Var.i;
            Handler r = ovc.r(null);
            synchronized (e60.s) {
                ScheduledExecutorService scheduledExecutorService = e60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new hv2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    e60.t = scheduledExecutorService;
                }
                e60.u++;
                scheduledExecutorService.schedule(new e47((Object) audioTrack, (Object) r, (Object) bk6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        q01 q01Var = this.l;
        q01Var.c = null;
        q01Var.a = -9223372036854775807L;
        q01Var.b = -9223372036854775807L;
        q01 q01Var2 = this.k;
        q01Var2.c = null;
        q01Var2.a = -9223372036854775807L;
        q01Var2.b = -9223372036854775807L;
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
            return ovc.e0(((j20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = h7f.b(((j20) this.p.e).a);
        nif.q(b != -2147483647);
        return ovc.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), ovc.e0(((j20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((se3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (se3) arrayDeque.remove();
        }
        se3 se3Var = this.w;
        long j2 = min - se3Var.c;
        long F = ovc.F(j2, se3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        re3 re3Var = this.b;
        if (isEmpty) {
            v5b v5bVar = (v5b) re3Var.d;
            if (v5bVar.isActive()) {
                if (v5bVar.o >= 1024) {
                    long j3 = v5bVar.n;
                    v5bVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = v5bVar.i.a;
                    int i2 = v5bVar.h.a;
                    long j4 = v5bVar.o;
                    j2 = i == i2 ? ovc.g0(j2, o, j4, RoundingMode.DOWN) : ovc.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (v5bVar.d * j2);
                }
            }
            se3 se3Var2 = this.w;
            j = se3Var2.b + j2;
            se3Var2.d = j2 - F;
        } else {
            se3 se3Var3 = this.w;
            j = se3Var3.b + F + se3Var3.d;
        }
        long j5 = ((n2b) re3Var.c).l;
        long e0 = ovc.e0(((j20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = ovc.e0(((j20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new og2(this, (byte) 26), 100L);
        }
        return e0;
    }

    public final f20 i(ew4 ew4Var) {
        f20 f20Var = new f20();
        f20Var.a = ew4Var;
        f20Var.b = e10.i;
        f20Var.e = 0;
        f20Var.f = -1;
        f20Var.b = this.u;
        f20Var.d = this.i != 0;
        f20Var.c = this.W;
        f20Var.e = this.T;
        f20Var.g = this.Y;
        f20Var.f = this.X;
        f20 f20Var2 = new f20();
        f20Var2.a = (ew4) f20Var.a;
        f20Var2.b = (e10) f20Var.b;
        f20Var2.c = (AudioDeviceInfo) f20Var.c;
        f20Var2.d = f20Var.d;
        f20Var2.e = f20Var.e;
        f20Var2.f = f20Var.f;
        f20Var2.g = f20Var.g;
        return f20Var2;
    }

    public final int j(ew4 ew4Var) {
        boolean z;
        if (!ovc.P(ew4Var.Q) || ew4Var.Q == 2) {
            z = false;
        } else {
            dw4 a = ew4Var.a();
            a.P = 2;
            ew4Var = new ew4(a);
            z = true;
        }
        byte b = ((g60) this.r).b(i(ew4Var)).d;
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
        nif.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    j20 j20Var = (j20) this.p.e;
                    i((ew4) this.o.d);
                    if (!((j20) this.o.e).equals(j20Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                e60 e60Var = this.t;
                if (e60Var != null && e60Var.c() && ((j20) this.p.e).k) {
                    this.t.e();
                    e60 e60Var2 = this.t;
                    ew4 ew4Var = (ew4) this.p.c;
                    e60Var2.d(ew4Var.R, ew4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        q01 q01Var = this.k;
        if (!p) {
            try {
            } catch (n50 e) {
                if (e.a) {
                    throw e;
                }
                q01Var.b(e);
                return false;
            }
        }
        q01Var.c = null;
        q01Var.a = -9223372036854775807L;
        q01Var.b = -9223372036854775807L;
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
            nif.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((j20) this.p.e).a, byteBuffer);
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
                bl2 bl2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = ovc.e0(((ew4) bl2Var.c).P, (bl2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    o50 o50Var = this.n;
                    if (o50Var != null) {
                        StringBuilder o = wz8.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        o50Var.b0(new p50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        o50 o50Var2 = this.n;
                        if (o50Var2 != null && j4 != 0) {
                            o50Var2.h0();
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
        e60 e60Var3 = this.t;
        h60 h60Var = e60Var3.e;
        long b = e60Var3.b();
        if (h60Var.v != j2 && b > 0) {
            h60Var.b.getClass();
            if (SystemClock.elapsedRealtime() - h60Var.v >= 200) {
                v0e.g("DefaultAudioSink", "Resetting stalled audio output");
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
        e60 e60Var = this.t;
        e60Var.getClass();
        return l > ovc.s(e60Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        e60 e60Var;
        boolean z;
        q01 q01Var = this.k;
        if (((Exception) q01Var.c) != null) {
            ((g60) ((te3) q01Var.d).r).getClass();
            synchronized (e60.s) {
                z = e60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < q01Var.b) {
                return false;
            }
        }
        try {
            e60Var = b((j20) this.p.e);
        } catch (n50 e) {
            j20 j20Var = (j20) this.p.e;
            int i = j20Var.f;
            boolean P = ovc.P(j20Var.a);
            bl2 bl2Var = this.p;
            if (P) {
                b = ((j20) bl2Var.e).b * bl2Var.b;
            } else {
                int i2 = ((ew4) bl2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = h7f.b(((j20) bl2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            j20 j20Var2 = (j20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(j20Var2.b, j20Var2.c, j20Var2.a));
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
                i20 a = ((j20) this.p.e).a();
                a.f = i;
                j20 j20Var3 = new j20(a);
                try {
                    e60 b2 = b(j20Var3);
                    this.p = this.p.c(j20Var3);
                    e60Var = b2;
                } catch (n50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((j20) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = e60Var;
        qe3 qe3Var = new qe3(this, (j20) this.p.e);
        this.j = qe3Var;
        e60Var.i.a(qe3Var);
        if (this.t.c()) {
            bl2 bl2Var2 = this.p;
            if (((j20) bl2Var2.e).k) {
                e60 e60Var2 = this.t;
                ew4 ew4Var = (ew4) bl2Var2.c;
                e60Var2.d(ew4Var.R, ew4Var.S);
            }
        }
        wv8 wv8Var = this.m;
        if (wv8Var != null) {
            this.t.f(wv8Var);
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
        o50 o50Var = this.n;
        if (o50Var != null) {
            Object obj = this.p.e;
            o50Var.T(new ewe());
            if (z2) {
                this.U = true;
                bl2 bl2Var3 = this.p;
                i20 a2 = ((j20) bl2Var3.e).a();
                a2.h = this.T;
                this.p = bl2Var3.c(new j20(a2));
                bl2 bl2Var4 = this.o;
                if (bl2Var4 != null) {
                    i20 a3 = ((j20) bl2Var4.e).a();
                    a3.h = this.T;
                    this.o = bl2Var4.c(new j20(a3));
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
            e60 e60Var = this.t;
            h60 h60Var = e60Var.e;
            h60Var.e();
            if (h60Var.u == -9223372036854775807L) {
                h60Var.h.a(0);
            }
            h60Var.w = h60Var.a();
            if (!e60Var.j || e60Var.c()) {
                e60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            e60 e60Var = this.t;
            h60 h60Var = e60Var.e;
            if (h60Var.u != -9223372036854775807L) {
                h60Var.b.getClass();
                h60Var.u = ovc.X(SystemClock.elapsedRealtime());
            }
            h60Var.j = ovc.e0(h60Var.e, h60Var.a());
            h60Var.h.a(0);
            if (!e60Var.j || e60Var.c()) {
                e60Var.a.play();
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
        e60 e60Var = this.t;
        if (e60Var.j) {
            return;
        }
        e60Var.j = true;
        h60 h60Var = e60Var.e;
        long b = e60Var.b();
        h60Var.w = h60Var.a();
        h60Var.b.getClass();
        h60Var.u = ovc.X(SystemClock.elapsedRealtime());
        h60Var.x = b;
        e60Var.a.stop();
        e60Var.o = 0;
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
        bl2 bl2Var = this.p;
        if (bl2Var != null) {
            bl2 bl2Var2 = this.o;
            if (bl2Var2 != null) {
                this.p = bl2Var2;
                this.o = null;
                bl2Var = bl2Var2;
            }
            try {
                this.p = this.p.c(((g60) this.r).c(i((ew4) bl2Var.d)));
            } catch (e20 e) {
                ffa.o(new m50(e, (ew4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        xu4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((g40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        b40 b40Var = this.q;
        if (b40Var != null) {
            b40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            e60 e60Var = this.t;
            bv8 bv8Var = this.x;
            AudioTrack audioTrack = e60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ovc.i(bv8Var.a, 0.1f, 8.0f)).setPitch(ovc.i(bv8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                v0e.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            h60 h60Var = e60Var.e;
            h60Var.i = audioTrack.getPlaybackParams().getSpeed();
            h60Var.h.a(0);
            h60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new bv8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(k20 k20Var) {
        if (k20Var.equals(this.r)) {
            return;
        }
        ((g60) this.r).d();
        this.r = k20Var;
        pe3 pe3Var = this.s;
        if (pe3Var != null) {
            g60 g60Var = (g60) k20Var;
            g60Var.f();
            bk6 bk6Var = g60Var.e;
            if (bk6Var == null) {
                bk6Var = new bk6(Thread.currentThread());
                g60Var.e = bk6Var;
            }
            bk6Var.a(pe3Var);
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
