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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pb3 implements h40 {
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
    public fb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final u07 b;
    public boolean b0;
    public final yi1 c;
    public long c0;
    public final jbc d;
    public long d0;
    public final hyb e;
    public Handler e0;
    public final hyb f;
    public final de9 g;
    public final ArrayDeque h;
    public byte i;
    public nb3 j;
    public final fz0 k;
    public final fz0 l;
    public yk8 m;
    public e40 n;
    public qi2 o;
    public qi2 p;
    public u20 q;
    public d10 r;
    public mb3 s;
    public u40 t;
    public a00 u;
    public ob3 v;
    public ob3 w;
    public ek8 x;
    public boolean y;
    public long z;

    public pb3(m30 m30Var) {
        int deviceId;
        Context context = (Context) m30Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = a00.i;
        this.b = (u07) m30Var.d;
        this.i = (byte) 0;
        this.r = (w40) m30Var.f;
        yi1 yi1Var = new yi1();
        this.c = yi1Var;
        jbc jbcVar = new jbc();
        jbcVar.m = mhc.b;
        this.d = jbcVar;
        this.e = new hyb((byte) 1);
        this.f = new hyb((byte) 0);
        this.g = or5.v(jbcVar, yi1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new fb0();
        ek8 ek8Var = ek8.d;
        this.w = new ob3(ek8Var, 0L, 0L);
        this.x = ek8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new fz0(this);
        this.l = new fz0(this);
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
            return (int) ((a1f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = mhc.a;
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
                                        af8.d();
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
                            af8.d();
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
                                    String str2 = mhc.a;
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
                            return bo7.e(new ne1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            rmb.g(nm9.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return bf3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(fb0 fb0Var) {
        if (this.V.equals(fb0Var)) {
            return;
        }
        fb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = fb0Var;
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
        y1f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) mhc.b0(mhc.T(20L), ((c10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    qi2 qi2Var = this.p;
                    int i4 = ((c10) qi2Var.e).a;
                    int i5 = qi2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = mhc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = mhc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                rmb.c();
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
                                            rmb.c();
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

    public final void C(ek8 ek8Var) {
        if (E()) {
            this.x = ek8Var;
            x();
            return;
        }
        ek8 ek8Var2 = new ek8(mhc.h(ek8Var.a, 0.1f, 8.0f), mhc.h(ek8Var.b, 0.1f, 8.0f));
        this.x = ek8Var2;
        ob3 ob3Var = new ob3(ek8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ob3Var;
        } else {
            this.w = ob3Var;
        }
    }

    public final void D(long j) {
        long j2;
        qi2 qi2Var = this.p;
        this.q = (u20) qi2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((exb) qi2Var.g) != exb.a && qi2Var.h != null) {
                bxb bxbVar = new bxb();
                qi2 qi2Var2 = this.p;
                ((exb) qi2Var2.g).g(qi2Var2.h, bxbVar);
                j2 += bxbVar.e;
            }
        }
        u20 u20Var = this.q;
        w20 w20Var = new w20();
        qi2 qi2Var3 = this.p;
        w20Var.b = (exb) qi2Var3.g;
        w20Var.c = qi2Var3.h;
        w20Var.a = j2;
        x20 a = w20Var.a();
        de9 de9Var = u20Var.a;
        ArrayList arrayList = u20Var.b;
        arrayList.clear();
        u20Var.d = false;
        for (int i = 0; i < de9Var.d; i++) {
            z20 z20Var = (z20) de9Var.get(i);
            z20Var.c(a);
            if (z20Var.isActive()) {
                w20 w20Var2 = new w20();
                long j3 = a.a;
                w20Var2.a = j3;
                w20Var2.b = a.b;
                w20Var2.c = a.c;
                w20Var2.a = z20Var.g(j3);
                a = w20Var2.a();
                arrayList.add(z20Var);
            }
        }
        u20Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= u20Var.a(); i2++) {
            u20Var.c[i2] = ((z20) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        qi2 qi2Var = this.p;
        return qi2Var != null && ((c10) qi2Var.e).j;
    }

    public final void a(long j) {
        ek8 ek8Var;
        boolean E = E();
        boolean z = false;
        u07 u07Var = this.b;
        if (E) {
            ek8Var = ek8.d;
        } else {
            if (this.Y || !this.p.d()) {
                ek8Var = ek8.d;
            } else {
                int i = ((jq4) this.p.c).Q;
                ek8Var = this.x;
                gta gtaVar = (gta) u07Var.d;
                float f = ek8Var.a;
                y1f.f(f > 0.0f);
                if (gtaVar.b != f) {
                    gtaVar.b = f;
                    gtaVar.h = true;
                }
                float f2 = ek8Var.b;
                y1f.f(f2 > 0.0f);
                if (gtaVar.c != f2) {
                    gtaVar.c = f2;
                    gtaVar.h = true;
                }
            }
            this.x = ek8Var;
        }
        ek8 ek8Var2 = ek8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((jq4) this.p.c).Q;
            z = this.y;
            ((fqa) u07Var.c).j = z;
        }
        this.y = z;
        this.h.add(new ob3(ek8Var2, Math.max(0L, j), mhc.Z(((c10) this.p.e).b, l())));
        D(j);
        e40 e40Var = this.n;
        if (e40Var != null) {
            e40Var.i(this.y);
        }
    }

    public final u40 b(c10 c10Var) {
        try {
            return ((w40) this.r).a(c10Var);
        } catch (a10 e) {
            d40 d40Var = new d40(c10Var.b, c10Var.c, c10Var.a, c10Var.f, (jq4) this.p.c, c10Var.e, e);
            e40 e40Var = this.n;
            if (e40Var == null) {
                throw d40Var;
            }
            e40Var.e0(d40Var);
            throw d40Var;
        }
    }

    public final void c(b40 b40Var) {
        int i;
        u20 u20Var;
        jq4 jq4Var;
        int i2;
        if (this.s == null && this.a != null) {
            mb3 mb3Var = new mb3(this);
            this.s = mb3Var;
            w40 w40Var = (w40) this.r;
            w40Var.f();
            ib6 ib6Var = w40Var.e;
            if (ib6Var == null) {
                ib6Var = new ib6(Thread.currentThread());
                w40Var.e = ib6Var;
            }
            ib6Var.a(mb3Var);
        }
        jq4 jq4Var2 = b40Var.a;
        String str = jq4Var2.t;
        int i3 = jq4Var2.N;
        int i4 = jq4Var2.Q;
        if ("audio/raw".equals(str)) {
            y1f.f(mhc.N(i4));
            int u = mhc.u(i4) * i3;
            lr5 lr5Var = new lr5(4);
            lr5Var.d(this.g);
            lr5Var.c(this.e);
            z20[] z20VarArr = (z20[]) this.b.b;
            int length = z20VarArr.length;
            o0f.a(length, z20VarArr);
            lr5Var.e(length);
            System.arraycopy(z20VarArr, 0, lr5Var.a, lr5Var.b, length);
            lr5Var.b += length;
            u20 u20Var2 = new u20(lr5Var.f());
            if (u20Var2.equals(this.q)) {
                u20Var2 = this.q;
            }
            int i5 = jq4Var2.R;
            int i6 = jq4Var2.S;
            jbc jbcVar = this.d;
            jbcVar.i = i5;
            jbcVar.j = i6;
            this.c.i = b40Var.b;
            v20 v20Var = new v20(jq4Var2.P, i3, i4);
            try {
                de9 de9Var = u20Var2.a;
                if (v20Var.equals(v20.e)) {
                    throw new y20(v20Var);
                }
                for (int i7 = 0; i7 < de9Var.d; i7++) {
                    z20 z20Var = (z20) de9Var.get(i7);
                    v20 e = z20Var.e(v20Var);
                    if (z20Var.isActive()) {
                        y1f.p(!e.equals(v20.e));
                        v20Var = e;
                    }
                }
                int i8 = v20Var.b;
                int i9 = v20Var.c;
                iq4 a = jq4Var2.a();
                a.P = i9;
                a.O = v20Var.a;
                a.M = i8;
                a.N = i8 == i3 ? jq4Var2.O : -1;
                jq4 jq4Var3 = new jq4(a);
                i = u;
                u20Var = u20Var2;
                i2 = mhc.u(i9) * i8;
                jq4Var = jq4Var3;
            } catch (y20 e2) {
                throw new c40(e2, jq4Var2);
            }
        } else {
            mr5 mr5Var = or5.b;
            i = -1;
            u20Var = new u20(de9.e);
            jq4Var = jq4Var2;
            i2 = -1;
        }
        y00 i10 = i(jq4Var);
        jq4 jq4Var4 = (jq4) i10.a;
        try {
            c10 c = ((w40) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new c40("Invalid output encoding (isOffload=" + z + ")", jq4Var4);
            }
            if (c.c == 0) {
                throw new c40("Invalid output channel config (isOffload=" + z + ")", jq4Var4);
            }
            this.a0 = false;
            exb exbVar = b40Var.c;
            y27 y27Var = b40Var.d;
            qi2 qi2Var = new qi2(jq4Var2, jq4Var, i, i2, c, u20Var, exbVar, y27Var != null ? y27Var.a : null);
            if (p()) {
                this.o = qi2Var;
            } else {
                this.p = qi2Var;
            }
        } catch (x00 e3) {
            throw new c40(e3, jq4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        e40 e40Var;
        e40 e40Var2;
        boolean z;
        fz0 fz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) fz0Var.c) != null) {
            ((w40) ((pb3) fz0Var.d).r).getClass();
            synchronized (u40.s) {
                z = u40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < fz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            fz0Var.c = null;
            fz0Var.a = -9223372036854775807L;
            fz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (e40Var2 = this.n) != null && !g && !this.b0) {
                    e40Var2.A();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            qi2 qi2Var = this.p;
            if (g) {
                if (!qi2Var.d()) {
                    y1f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (qi2Var.d() || remaining2 <= 0) {
                return;
            }
            y1f.p(this.E > 0);
            long b0 = mhc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (w00 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((c10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                g40 g40Var = new g40(e.a, (jq4) this.p.c, r2);
                e40Var = this.n;
                if (e40Var != null) {
                    e40Var.e0(g40Var);
                }
                if (!z2) {
                    throw g40Var;
                }
                fz0Var.b(g40Var);
                return;
            }
            r2 = false;
            g40 g40Var2 = new g40(e.a, (jq4) this.p.c, r2);
            e40Var = this.n;
            if (e40Var != null) {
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
        u20 u20Var = this.q;
        if (u20Var.c() && !u20Var.d) {
            u20Var.d = true;
            ((z20) u20Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        p40 p40Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ob3(this.x, 0L, 0L);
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
            qi2 qi2Var = this.o;
            if (qi2Var != null) {
                this.p = qi2Var;
                this.o = null;
            }
            u40 u40Var = this.t;
            if (u40Var.e.d.getPlayState() == 3) {
                u40Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && u40Var.c()) {
                t40 t40Var = u40Var.h;
                t40Var.getClass();
                t40Var.a();
            }
            if (i >= 24 && (p40Var = u40Var.d) != null) {
                p40Var.b();
                u40Var.d = null;
            }
            AudioTrack audioTrack = u40Var.a;
            ib6 ib6Var = u40Var.i;
            Handler q = mhc.q(null);
            synchronized (u40.s) {
                ScheduledExecutorService scheduledExecutorService = u40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new h30((byte) 9));
                    u40.t = scheduledExecutorService;
                }
                u40.u++;
                scheduledExecutorService.schedule(new gv6((Object) audioTrack, (Object) q, (Object) ib6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        fz0 fz0Var = this.l;
        fz0Var.c = null;
        fz0Var.a = -9223372036854775807L;
        fz0Var.b = -9223372036854775807L;
        fz0 fz0Var2 = this.k;
        fz0Var2.c = null;
        fz0Var2.a = -9223372036854775807L;
        fz0Var2.b = -9223372036854775807L;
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
            return mhc.Z(((c10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = rqe.b(((c10) this.p.e).a);
        y1f.p(b != -2147483647);
        return mhc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), mhc.Z(((c10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((ob3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (ob3) arrayDeque.remove();
        }
        ob3 ob3Var = this.w;
        long j2 = min - ob3Var.c;
        long D = mhc.D(j2, ob3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        u07 u07Var = this.b;
        if (isEmpty) {
            gta gtaVar = (gta) u07Var.d;
            if (gtaVar.isActive()) {
                if (gtaVar.m >= 1024) {
                    long j3 = gtaVar.l;
                    gtaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = gtaVar.g.a;
                    int i2 = gtaVar.f.a;
                    long j4 = gtaVar.m;
                    j2 = i == i2 ? mhc.b0(j2, o, j4, RoundingMode.DOWN) : mhc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (gtaVar.b * j2);
                }
            }
            ob3 ob3Var2 = this.w;
            j = ob3Var2.b + j2;
            ob3Var2.d = j2 - D;
        } else {
            ob3 ob3Var3 = this.w;
            j = ob3Var3.b + D + ob3Var3.d;
        }
        long j5 = ((fqa) u07Var.c).l;
        long Z = mhc.Z(((c10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = mhc.Z(((c10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new od2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final y00 i(jq4 jq4Var) {
        y00 y00Var = new y00();
        y00Var.a = jq4Var;
        y00Var.b = a00.i;
        y00Var.e = 0;
        y00Var.f = -1;
        y00Var.b = this.u;
        y00Var.d = this.i != 0;
        y00Var.c = this.W;
        y00Var.e = this.T;
        y00Var.g = this.Y;
        y00Var.f = this.X;
        y00 y00Var2 = new y00();
        y00Var2.a = (jq4) y00Var.a;
        y00Var2.b = (a00) y00Var.b;
        y00Var2.c = (AudioDeviceInfo) y00Var.c;
        y00Var2.d = y00Var.d;
        y00Var2.e = y00Var.e;
        y00Var2.f = y00Var.f;
        y00Var2.g = y00Var.g;
        return y00Var2;
    }

    public final int j(jq4 jq4Var) {
        boolean z;
        if (!mhc.N(jq4Var.Q) || jq4Var.Q == 2) {
            z = false;
        } else {
            iq4 a = jq4Var.a();
            a.P = 2;
            jq4Var = new jq4(a);
            z = true;
        }
        byte b = ((w40) this.r).b(i(jq4Var)).d;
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
        y1f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    c10 c10Var = (c10) this.p.e;
                    i((jq4) this.o.d);
                    if (!((c10) this.o.e).equals(c10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                u40 u40Var = this.t;
                if (u40Var != null && u40Var.c() && ((c10) this.p.e).k) {
                    this.t.e();
                    u40 u40Var2 = this.t;
                    jq4 jq4Var = (jq4) this.p.c;
                    u40Var2.d(jq4Var.R, jq4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        fz0 fz0Var = this.k;
        if (!p) {
            try {
            } catch (d40 e) {
                if (e.a) {
                    throw e;
                }
                fz0Var.b(e);
                return false;
            }
        }
        fz0Var.c = null;
        fz0Var.a = -9223372036854775807L;
        fz0Var.b = -9223372036854775807L;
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
            y1f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((c10) this.p.e).a, byteBuffer);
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
                qi2 qi2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = mhc.Z(((jq4) qi2Var.c).P, (qi2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    e40 e40Var = this.n;
                    if (e40Var != null) {
                        StringBuilder o = zo8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        e40Var.e0(new f40(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        e40 e40Var2 = this.n;
                        if (e40Var2 != null && j4 != 0) {
                            e40Var2.i0();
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
        u40 u40Var3 = this.t;
        x40 x40Var = u40Var3.e;
        long b = u40Var3.b();
        if (x40Var.v != j2 && b > 0) {
            x40Var.b.getClass();
            if (SystemClock.elapsedRealtime() - x40Var.v >= 200) {
                bld.f("DefaultAudioSink", "Resetting stalled audio output");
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
        u40 u40Var = this.t;
        u40Var.getClass();
        return l > mhc.b0(a, (long) u40Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        u40 u40Var;
        boolean z;
        fz0 fz0Var = this.k;
        if (((Exception) fz0Var.c) != null) {
            ((w40) ((pb3) fz0Var.d).r).getClass();
            synchronized (u40.s) {
                z = u40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < fz0Var.b) {
                return false;
            }
        }
        try {
            u40Var = b((c10) this.p.e);
        } catch (d40 e) {
            c10 c10Var = (c10) this.p.e;
            int i = c10Var.f;
            boolean N = mhc.N(c10Var.a);
            qi2 qi2Var = this.p;
            if (N) {
                b = ((c10) qi2Var.e).b * qi2Var.b;
            } else {
                int i2 = ((jq4) qi2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = rqe.b(((c10) qi2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            c10 c10Var2 = (c10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(c10Var2.b, c10Var2.c, c10Var2.a));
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
                b10 a = ((c10) this.p.e).a();
                a.f = i;
                c10 c10Var3 = new c10(a);
                try {
                    u40 b2 = b(c10Var3);
                    this.p = this.p.c(c10Var3);
                    u40Var = b2;
                } catch (d40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((c10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = u40Var;
        nb3 nb3Var = new nb3(this, (c10) this.p.e);
        this.j = nb3Var;
        u40Var.i.a(nb3Var);
        if (this.t.c()) {
            qi2 qi2Var2 = this.p;
            if (((c10) qi2Var2.e).k) {
                u40 u40Var2 = this.t;
                jq4 jq4Var = (jq4) qi2Var2.c;
                u40Var2.d(jq4Var.R, jq4Var.S);
            }
        }
        yk8 yk8Var = this.m;
        if (yk8Var != null) {
            this.t.f(yk8Var);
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
        e40 e40Var = this.n;
        if (e40Var != null) {
            Object obj = this.p.e;
            e40Var.J(new pi5((byte) 14));
            if (z2) {
                this.U = true;
                qi2 qi2Var3 = this.p;
                b10 a2 = ((c10) qi2Var3.e).a();
                a2.h = this.T;
                this.p = qi2Var3.c(new c10(a2));
                qi2 qi2Var4 = this.o;
                if (qi2Var4 != null) {
                    b10 a3 = ((c10) qi2Var4.e).a();
                    a3.h = this.T;
                    this.o = qi2Var4.c(new c10(a3));
                }
                this.n.f(this.T);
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
            u40 u40Var = this.t;
            x40 x40Var = u40Var.e;
            x40Var.e();
            if (x40Var.u == -9223372036854775807L) {
                x40Var.h.a(0);
            }
            x40Var.w = x40Var.a();
            if (!u40Var.j || u40Var.c()) {
                u40Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            u40 u40Var = this.t;
            x40 x40Var = u40Var.e;
            if (x40Var.u != -9223372036854775807L) {
                x40Var.b.getClass();
                x40Var.u = mhc.T(SystemClock.elapsedRealtime());
            }
            x40Var.j = mhc.Z(x40Var.e, x40Var.a());
            x40Var.h.a(0);
            if (!u40Var.j || u40Var.c()) {
                u40Var.a.play();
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
        u40 u40Var = this.t;
        if (u40Var.j) {
            return;
        }
        u40Var.j = true;
        x40 x40Var = u40Var.e;
        long b = u40Var.b();
        x40Var.w = x40Var.a();
        x40Var.b.getClass();
        x40Var.u = mhc.T(SystemClock.elapsedRealtime());
        x40Var.x = b;
        u40Var.a.stop();
        u40Var.o = 0;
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
                    u20 u20Var = this.q;
                    if (u20Var.c()) {
                        ByteBuffer byteBuffer3 = u20Var.c[u20Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            u20Var.d(z20.a);
                            byteBuffer = u20Var.c[u20Var.a()];
                        }
                    } else {
                        byteBuffer = z20.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        u20 u20Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (u20Var2.c() && !u20Var2.d) {
                            u20Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        qi2 qi2Var = this.p;
        if (qi2Var != null) {
            qi2 qi2Var2 = this.o;
            if (qi2Var2 != null) {
                this.p = qi2Var2;
                this.o = null;
                qi2Var = qi2Var2;
            }
            try {
                this.p = this.p.c(((w40) this.r).c(i((jq4) qi2Var.d)));
            } catch (x00 e) {
                wka.k(new c40(e, (jq4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mr5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((z20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        u20 u20Var = this.q;
        if (u20Var != null) {
            de9 de9Var = u20Var.a;
            for (int i = 0; i < de9Var.d; i++) {
                z20 z20Var = (z20) de9Var.get(i);
                z20Var.c(x20.d);
                z20Var.reset();
            }
            u20Var.b.clear();
            u20Var.c = new ByteBuffer[0];
            v20 v20Var = v20.e;
            u20Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            u40 u40Var = this.t;
            ek8 ek8Var = this.x;
            AudioTrack audioTrack = u40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(mhc.h(ek8Var.a, 0.1f, 8.0f)).setPitch(mhc.h(ek8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bld.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            x40 x40Var = u40Var.e;
            x40Var.i = audioTrack.getPlaybackParams().getSpeed();
            x40Var.h.a(0);
            x40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new ek8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(d10 d10Var) {
        if (d10Var.equals(this.r)) {
            return;
        }
        ((w40) this.r).d();
        this.r = d10Var;
        mb3 mb3Var = this.s;
        if (mb3Var != null) {
            w40 w40Var = (w40) d10Var;
            w40Var.f();
            ib6 ib6Var = w40Var.e;
            if (ib6Var == null) {
                ib6Var = new ib6(Thread.currentThread());
                w40Var.e = ib6Var;
            }
            ib6Var.a(mb3Var);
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
