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
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nc3 implements a50 {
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
    public yb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final f27 b;
    public boolean b0;
    public final rj1 c;
    public long c0;
    public final wdc d;
    public long d0;
    public final v0c e;
    public Handler e0;
    public final v0c f;
    public final ig9 g;
    public final ArrayDeque h;
    public byte i;
    public lc3 j;
    public final xz0 k;
    public final xz0 l;
    public cn8 m;
    public x40 n;
    public ij2 o;
    public ij2 p;
    public n30 q;
    public w10 r;
    public kc3 s;
    public n50 t;
    public t00 u;
    public mc3 v;
    public mc3 w;
    public im8 x;
    public boolean y;
    public long z;

    public nc3(f40 f40Var) {
        int deviceId;
        Context context = (Context) f40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = t00.i;
        this.b = (f27) f40Var.d;
        this.i = (byte) 0;
        this.r = (p50) f40Var.f;
        rj1 rj1Var = new rj1();
        this.c = rj1Var;
        wdc wdcVar = new wdc();
        wdcVar.m = dkc.b;
        this.d = wdcVar;
        this.e = new v0c((byte) 1);
        this.f = new v0c((byte) 0);
        this.g = ys5.v(wdcVar, rj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new yb0();
        im8 im8Var = im8.d;
        this.w = new mc3(im8Var, 0L, 0L);
        this.x = im8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new xz0(this);
        this.l = new xz0(this);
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
            return (int) ((u3f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = dkc.a;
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
                                        hb8.i();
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
                            hb8.i();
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
                                    String str2 = dkc.a;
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
                            return ip7.e(new ef1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            fpb.c(to9.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ag3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(yb0 yb0Var) {
        if (this.V.equals(yb0Var)) {
            return;
        }
        yb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = yb0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00e9, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0183, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
    
        r9 = r9 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00eb, code lost:
    
        r9 = (-r9) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d7, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x018a, code lost:
    
        r9 = r9 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0185, code lost:
    
        r9 = (-r9) * (-2.1474836E9f);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        byte b;
        int i2;
        int i3;
        float h;
        float f;
        double max;
        double d;
        u4f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) dkc.b0(dkc.T(20L), ((v10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    ij2 ij2Var = this.p;
                    int i4 = ((v10) ij2Var.e).a;
                    int i5 = ij2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = dkc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                } else if (i4 == 21) {
                                    i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i4 != 22) {
                                    if (i4 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i4 == 1342177280) {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                        i2 = (byteBuffer.get() & 255) << 8;
                                    } else if (i4 != 1610612736) {
                                        if (i4 == 1879048192) {
                                            max = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        } else if (i4 == 1895825408) {
                                            h = dkc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                fpb.b();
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
                            int i7 = (int) ((i3 * i6) / j);
                            if (i4 != 2) {
                                byteBuffer2.put((byte) (i7 >> 16));
                                byteBuffer2.put((byte) (i7 >> 24));
                            } else if (i4 == 3) {
                                byteBuffer2.put((byte) ((i7 >> 24) + 128));
                            } else if (i4 != 4) {
                                if (i4 == 21) {
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 22) {
                                    byteBuffer2.put((byte) i7);
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 268435456) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                } else if (i4 == 1342177280) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                } else if (i4 == 1610612736) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) i7);
                                } else if (i4 != 1879048192) {
                                    if (i4 == 1895825408) {
                                        byteBuffer2.putInt(Integer.reverseBytes(Float.floatToIntBits(i7 < 0 ? (-i7) / (-2.1474836E9f) : i7 / 2.1474836E9f)));
                                    } else {
                                        if (i4 != 1912602624) {
                                            fpb.b();
                                            return;
                                        }
                                        byteBuffer2.putLong(Long.reverseBytes(Double.doubleToLongBits(i7 < 0 ? (-i7) / (-2.147483648E9d) : i7 / 2.147483647E9d)));
                                    }
                                } else if (i7 < 0) {
                                    byteBuffer2.putDouble((-i7) / (-2.147483648E9d));
                                } else {
                                    byteBuffer2.putDouble(i7 / 2.147483647E9d);
                                }
                            } else if (i7 < 0) {
                                byteBuffer2.putFloat((-i7) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i7 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i5) {
                                i6++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i72 = (int) ((i3 * i6) / j);
                        if (i4 != 2) {
                        }
                        if (byteBuffer.position() != position + i5) {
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

    public final void C(im8 im8Var) {
        if (E()) {
            this.x = im8Var;
            x();
            return;
        }
        im8 im8Var2 = new im8(dkc.h(im8Var.a, 0.1f, 8.0f), dkc.h(im8Var.b, 0.1f, 8.0f));
        this.x = im8Var2;
        mc3 mc3Var = new mc3(im8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = mc3Var;
        } else {
            this.w = mc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ij2 ij2Var = this.p;
        this.q = (n30) ij2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((uzb) ij2Var.g) != uzb.a && ij2Var.h != null) {
                rzb rzbVar = new rzb();
                ij2 ij2Var2 = this.p;
                ((uzb) ij2Var2.g).g(ij2Var2.h, rzbVar);
                j2 += rzbVar.e;
            }
        }
        n30 n30Var = this.q;
        p30 p30Var = new p30();
        ij2 ij2Var3 = this.p;
        p30Var.b = (uzb) ij2Var3.g;
        p30Var.c = ij2Var3.h;
        p30Var.a = j2;
        q30 a = p30Var.a();
        ig9 ig9Var = n30Var.a;
        ArrayList arrayList = n30Var.b;
        arrayList.clear();
        n30Var.d = false;
        for (int i = 0; i < ig9Var.d; i++) {
            s30 s30Var = (s30) ig9Var.get(i);
            s30Var.c(a);
            if (s30Var.isActive()) {
                p30 p30Var2 = new p30();
                long j3 = a.a;
                p30Var2.a = j3;
                p30Var2.b = a.b;
                p30Var2.c = a.c;
                p30Var2.a = s30Var.g(j3);
                a = p30Var2.a();
                arrayList.add(s30Var);
            }
        }
        n30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= n30Var.a(); i2++) {
            n30Var.c[i2] = ((s30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        ij2 ij2Var = this.p;
        return ij2Var != null && ((v10) ij2Var.e).j;
    }

    public final void a(long j) {
        im8 im8Var;
        boolean E = E();
        boolean z = false;
        f27 f27Var = this.b;
        if (E) {
            im8Var = im8.d;
        } else {
            if (this.Y || !this.p.d()) {
                im8Var = im8.d;
            } else {
                int i = ((or4) this.p.c).Q;
                im8Var = this.x;
                uva uvaVar = (uva) f27Var.d;
                float f = im8Var.a;
                u4f.f(f > 0.0f);
                if (uvaVar.b != f) {
                    uvaVar.b = f;
                    uvaVar.h = true;
                }
                float f2 = im8Var.b;
                u4f.f(f2 > 0.0f);
                if (uvaVar.c != f2) {
                    uvaVar.c = f2;
                    uvaVar.h = true;
                }
            }
            this.x = im8Var;
        }
        im8 im8Var2 = im8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((or4) this.p.c).Q;
            z = this.y;
            ((osa) f27Var.c).j = z;
        }
        this.y = z;
        this.h.add(new mc3(im8Var2, Math.max(0L, j), dkc.Z(((v10) this.p.e).b, l())));
        D(j);
        x40 x40Var = this.n;
        if (x40Var != null) {
            x40Var.h(this.y);
        }
    }

    public final n50 b(v10 v10Var) {
        try {
            return ((p50) this.r).a(v10Var);
        } catch (t10 e) {
            w40 w40Var = new w40(v10Var.b, v10Var.c, v10Var.a, v10Var.f, (or4) this.p.c, v10Var.e, e);
            x40 x40Var = this.n;
            if (x40Var == null) {
                throw w40Var;
            }
            x40Var.n0(w40Var);
            throw w40Var;
        }
    }

    public final void c(u40 u40Var) {
        int i;
        n30 n30Var;
        or4 or4Var;
        int i2;
        if (this.s == null && this.a != null) {
            kc3 kc3Var = new kc3(this);
            this.s = kc3Var;
            p50 p50Var = (p50) this.r;
            p50Var.f();
            sc6 sc6Var = p50Var.e;
            if (sc6Var == null) {
                sc6Var = new sc6(Thread.currentThread());
                p50Var.e = sc6Var;
            }
            sc6Var.a(kc3Var);
        }
        or4 or4Var2 = u40Var.a;
        String str = or4Var2.t;
        int i3 = or4Var2.N;
        int i4 = or4Var2.Q;
        if ("audio/raw".equals(str)) {
            u4f.f(dkc.N(i4));
            int u = dkc.u(i4) * i3;
            vs5 vs5Var = new vs5(4);
            vs5Var.d(this.g);
            vs5Var.c(this.e);
            s30[] s30VarArr = (s30[]) this.b.b;
            int length = s30VarArr.length;
            i3f.a(length, s30VarArr);
            vs5Var.e(length);
            System.arraycopy(s30VarArr, 0, vs5Var.a, vs5Var.b, length);
            vs5Var.b += length;
            n30 n30Var2 = new n30(vs5Var.f());
            if (n30Var2.equals(this.q)) {
                n30Var2 = this.q;
            }
            int i5 = or4Var2.R;
            int i6 = or4Var2.S;
            wdc wdcVar = this.d;
            wdcVar.i = i5;
            wdcVar.j = i6;
            this.c.i = u40Var.b;
            o30 o30Var = new o30(or4Var2.P, i3, i4);
            try {
                ig9 ig9Var = n30Var2.a;
                if (o30Var.equals(o30.e)) {
                    throw new r30(o30Var);
                }
                for (int i7 = 0; i7 < ig9Var.d; i7++) {
                    s30 s30Var = (s30) ig9Var.get(i7);
                    o30 e = s30Var.e(o30Var);
                    if (s30Var.isActive()) {
                        u4f.p(!e.equals(o30.e));
                        o30Var = e;
                    }
                }
                int i8 = o30Var.b;
                int i9 = o30Var.c;
                nr4 a = or4Var2.a();
                a.P = i9;
                a.O = o30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? or4Var2.O : -1;
                or4 or4Var3 = new or4(a);
                i = u;
                n30Var = n30Var2;
                i2 = dkc.u(i9) * i8;
                or4Var = or4Var3;
            } catch (r30 e2) {
                throw new v40(e2, or4Var2);
            }
        } else {
            ws5 ws5Var = ys5.b;
            i = -1;
            n30Var = new n30(ig9.e);
            or4Var = or4Var2;
            i2 = -1;
        }
        r10 i10 = i(or4Var);
        or4 or4Var4 = (or4) i10.a;
        try {
            v10 c = ((p50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new v40("Invalid output encoding (isOffload=" + z + ")", or4Var4);
            }
            if (c.c == 0) {
                throw new v40("Invalid output channel config (isOffload=" + z + ")", or4Var4);
            }
            this.a0 = false;
            uzb uzbVar = u40Var.c;
            j47 j47Var = u40Var.d;
            ij2 ij2Var = new ij2(or4Var2, or4Var, i, i2, c, n30Var, uzbVar, j47Var != null ? j47Var.a : null);
            if (p()) {
                this.o = ij2Var;
            } else {
                this.p = ij2Var;
            }
        } catch (q10 e3) {
            throw new v40(e3, or4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        x40 x40Var;
        x40 x40Var2;
        boolean z;
        xz0 xz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) xz0Var.c) != null) {
            ((p50) ((nc3) xz0Var.d).r).getClass();
            synchronized (n50.s) {
                z = n50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < xz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            xz0Var.c = null;
            xz0Var.a = -9223372036854775807L;
            xz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (x40Var2 = this.n) != null && !g && !this.b0) {
                    x40Var2.H();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            ij2 ij2Var = this.p;
            if (g) {
                if (!ij2Var.d()) {
                    u4f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (ij2Var.d() || remaining2 <= 0) {
                return;
            }
            u4f.p(this.E > 0);
            long b0 = dkc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (p10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((v10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                z40 z40Var = new z40(e.a, (or4) this.p.c, r2);
                x40Var = this.n;
                if (x40Var != null) {
                    x40Var.n0(z40Var);
                }
                if (!z2) {
                    throw z40Var;
                }
                xz0Var.b(z40Var);
                return;
            }
            r2 = false;
            z40 z40Var2 = new z40(e.a, (or4) this.p.c, r2);
            x40Var = this.n;
            if (x40Var != null) {
            }
            if (!z2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.c()) {
            d(Long.MIN_VALUE);
            return this.N == null;
        }
        n30 n30Var = this.q;
        if (n30Var.c() && !n30Var.d) {
            n30Var.d = true;
            ((s30) n30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        i50 i50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new mc3(this.x, 0L, 0L);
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
            n50 n50Var = this.t;
            if (n50Var.e.d.getPlayState() == 3) {
                n50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && n50Var.c()) {
                m50 m50Var = n50Var.h;
                m50Var.getClass();
                m50Var.a();
            }
            if (i >= 24 && (i50Var = n50Var.d) != null) {
                i50Var.b();
                n50Var.d = null;
            }
            AudioTrack audioTrack = n50Var.a;
            sc6 sc6Var = n50Var.i;
            Handler q = dkc.q(null);
            synchronized (n50.s) {
                ScheduledExecutorService scheduledExecutorService = n50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new a40((byte) 9));
                    n50.t = scheduledExecutorService;
                }
                n50.u++;
                scheduledExecutorService.schedule(new rw6((Object) audioTrack, (Object) q, (Object) sc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        xz0 xz0Var = this.l;
        xz0Var.c = null;
        xz0Var.a = -9223372036854775807L;
        xz0Var.b = -9223372036854775807L;
        xz0 xz0Var2 = this.k;
        xz0Var2.c = null;
        xz0Var2.a = -9223372036854775807L;
        xz0Var2.b = -9223372036854775807L;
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
            return dkc.Z(((v10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = kte.b(((v10) this.p.e).a);
        u4f.p(b != -2147483647);
        return dkc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), dkc.Z(((v10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((mc3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (mc3) arrayDeque.remove();
        }
        mc3 mc3Var = this.w;
        long j2 = min - mc3Var.c;
        long D = dkc.D(j2, mc3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        f27 f27Var = this.b;
        if (isEmpty) {
            uva uvaVar = (uva) f27Var.d;
            if (uvaVar.isActive()) {
                if (uvaVar.m >= 1024) {
                    long j3 = uvaVar.l;
                    uvaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = uvaVar.g.a;
                    int i2 = uvaVar.f.a;
                    long j4 = uvaVar.m;
                    j2 = i == i2 ? dkc.b0(j2, o, j4, RoundingMode.DOWN) : dkc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (uvaVar.b * j2);
                }
            }
            mc3 mc3Var2 = this.w;
            j = mc3Var2.b + j2;
            mc3Var2.d = j2 - D;
        } else {
            mc3 mc3Var3 = this.w;
            j = mc3Var3.b + D + mc3Var3.d;
        }
        long j5 = ((osa) f27Var.c).l;
        long Z = dkc.Z(((v10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = dkc.Z(((v10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new ge2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final r10 i(or4 or4Var) {
        r10 r10Var = new r10();
        r10Var.a = or4Var;
        r10Var.b = t00.i;
        r10Var.e = 0;
        r10Var.f = -1;
        r10Var.b = this.u;
        r10Var.d = this.i != 0;
        r10Var.c = this.W;
        r10Var.e = this.T;
        r10Var.g = this.Y;
        r10Var.f = this.X;
        r10 r10Var2 = new r10();
        r10Var2.a = (or4) r10Var.a;
        r10Var2.b = (t00) r10Var.b;
        r10Var2.c = (AudioDeviceInfo) r10Var.c;
        r10Var2.d = r10Var.d;
        r10Var2.e = r10Var.e;
        r10Var2.f = r10Var.f;
        r10Var2.g = r10Var.g;
        return r10Var2;
    }

    public final int j(or4 or4Var) {
        boolean z;
        if (!dkc.N(or4Var.Q) || or4Var.Q == 2) {
            z = false;
        } else {
            nr4 a = or4Var.a();
            a.P = 2;
            or4Var = new or4(a);
            z = true;
        }
        byte b = ((p50) this.r).b(i(or4Var)).d;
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
        u4f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    v10 v10Var = (v10) this.p.e;
                    i((or4) this.o.d);
                    if (!((v10) this.o.e).equals(v10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                n50 n50Var = this.t;
                if (n50Var != null && n50Var.c() && ((v10) this.p.e).k) {
                    this.t.e();
                    n50 n50Var2 = this.t;
                    or4 or4Var = (or4) this.p.c;
                    n50Var2.d(or4Var.R, or4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        xz0 xz0Var = this.k;
        if (!p) {
            try {
            } catch (w40 e) {
                if (e.a) {
                    throw e;
                }
                xz0Var.b(e);
                return false;
            }
        }
        xz0Var.c = null;
        xz0Var.a = -9223372036854775807L;
        xz0Var.b = -9223372036854775807L;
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
            u4f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((v10) this.p.e).a, byteBuffer);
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
                long Z = dkc.Z(((or4) ij2Var.c).P, (ij2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    x40 x40Var = this.n;
                    if (x40Var != null) {
                        StringBuilder o = er8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        x40Var.n0(new y40(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        x40 x40Var2 = this.n;
                        if (x40Var2 != null && j4 != 0) {
                            x40Var2.r0();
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
        n50 n50Var3 = this.t;
        q50 q50Var = n50Var3.e;
        long b = n50Var3.b();
        if (q50Var.v != j2 && b > 0) {
            q50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - q50Var.v >= 200) {
                vnd.f("DefaultAudioSink", "Resetting stalled audio output");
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
        n50 n50Var = this.t;
        n50Var.getClass();
        return l > dkc.b0(a, (long) n50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        n50 n50Var;
        boolean z;
        xz0 xz0Var = this.k;
        if (((Exception) xz0Var.c) != null) {
            ((p50) ((nc3) xz0Var.d).r).getClass();
            synchronized (n50.s) {
                z = n50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < xz0Var.b) {
                return false;
            }
        }
        try {
            n50Var = b((v10) this.p.e);
        } catch (w40 e) {
            v10 v10Var = (v10) this.p.e;
            int i = v10Var.f;
            boolean N = dkc.N(v10Var.a);
            ij2 ij2Var = this.p;
            if (N) {
                b = ((v10) ij2Var.e).b * ij2Var.b;
            } else {
                int i2 = ((or4) ij2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = kte.b(((v10) ij2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            v10 v10Var2 = (v10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(v10Var2.b, v10Var2.c, v10Var2.a));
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
                u10 a = ((v10) this.p.e).a();
                a.f = i;
                v10 v10Var3 = new v10(a);
                try {
                    n50 b2 = b(v10Var3);
                    this.p = this.p.c(v10Var3);
                    n50Var = b2;
                } catch (w40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((v10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = n50Var;
        lc3 lc3Var = new lc3(this, (v10) this.p.e);
        this.j = lc3Var;
        n50Var.i.a(lc3Var);
        if (this.t.c()) {
            ij2 ij2Var2 = this.p;
            if (((v10) ij2Var2.e).k) {
                n50 n50Var2 = this.t;
                or4 or4Var = (or4) ij2Var2.c;
                n50Var2.d(or4Var.R, or4Var.S);
            }
        }
        cn8 cn8Var = this.m;
        if (cn8Var != null) {
            this.t.f(cn8Var);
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
        x40 x40Var = this.n;
        if (x40Var != null) {
            Object obj = this.p.e;
            x40Var.R(new zj5((byte) 14));
            if (z2) {
                this.U = true;
                ij2 ij2Var3 = this.p;
                u10 a2 = ((v10) ij2Var3.e).a();
                a2.h = this.T;
                this.p = ij2Var3.c(new v10(a2));
                ij2 ij2Var4 = this.o;
                if (ij2Var4 != null) {
                    u10 a3 = ((v10) ij2Var4.e).a();
                    a3.h = this.T;
                    this.o = ij2Var4.c(new v10(a3));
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
            n50 n50Var = this.t;
            q50 q50Var = n50Var.e;
            q50Var.e();
            if (q50Var.u == -9223372036854775807L) {
                q50Var.h.a(0);
            }
            q50Var.w = q50Var.a();
            if (!n50Var.j || n50Var.c()) {
                n50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            n50 n50Var = this.t;
            q50 q50Var = n50Var.e;
            if (q50Var.u != -9223372036854775807L) {
                q50Var.b.getClass();
                q50Var.u = dkc.T(SystemClock.elapsedRealtime());
            }
            q50Var.j = dkc.Z(q50Var.e, q50Var.a());
            q50Var.h.a(0);
            if (!n50Var.j || n50Var.c()) {
                n50Var.a.play();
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
        n50 n50Var = this.t;
        if (n50Var.j) {
            return;
        }
        n50Var.j = true;
        q50 q50Var = n50Var.e;
        long b = n50Var.b();
        q50Var.w = q50Var.a();
        q50Var.b.getClass();
        q50Var.u = dkc.T(SystemClock.elapsedRealtime());
        q50Var.x = b;
        n50Var.a.stop();
        n50Var.o = 0;
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long j) {
        ByteBuffer byteBuffer;
        d(j);
        if (this.N == null) {
            if (!this.q.c()) {
                ByteBuffer byteBuffer2 = this.L;
                if (byteBuffer2 != null) {
                    B(byteBuffer2);
                    d(j);
                    return;
                }
                return;
            }
            while (!this.q.b()) {
                do {
                    n30 n30Var = this.q;
                    if (n30Var.c()) {
                        ByteBuffer byteBuffer3 = n30Var.c[n30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            n30Var.d(s30.a);
                            byteBuffer = n30Var.c[n30Var.a()];
                        }
                    } else {
                        byteBuffer = s30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        n30 n30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (n30Var2.c() && !n30Var2.d) {
                            n30Var2.d(byteBuffer5);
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
                this.p = this.p.c(((p50) this.r).c(i((or4) ij2Var.d)));
            } catch (q10 e) {
                dma.k(new v40(e, (or4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        ws5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((s30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        n30 n30Var = this.q;
        if (n30Var != null) {
            ig9 ig9Var = n30Var.a;
            for (int i = 0; i < ig9Var.d; i++) {
                s30 s30Var = (s30) ig9Var.get(i);
                s30Var.c(q30.d);
                s30Var.reset();
            }
            n30Var.b.clear();
            n30Var.c = new ByteBuffer[0];
            o30 o30Var = o30.e;
            n30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            n50 n50Var = this.t;
            im8 im8Var = this.x;
            AudioTrack audioTrack = n50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(dkc.h(im8Var.a, 0.1f, 8.0f)).setPitch(dkc.h(im8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                vnd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            q50 q50Var = n50Var.e;
            q50Var.i = audioTrack.getPlaybackParams().getSpeed();
            q50Var.h.a(0);
            q50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new im8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(w10 w10Var) {
        if (w10Var.equals(this.r)) {
            return;
        }
        ((p50) this.r).d();
        this.r = w10Var;
        kc3 kc3Var = this.s;
        if (kc3Var != null) {
            p50 p50Var = (p50) w10Var;
            p50Var.f();
            sc6 sc6Var = p50Var.e;
            if (sc6Var == null) {
                sc6Var = new sc6(Thread.currentThread());
                p50Var.e = sc6Var;
            }
            sc6Var.a(kc3Var);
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
