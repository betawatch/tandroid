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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jc3 implements v40 {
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
    public tb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final p17 b;
    public boolean b0;
    public final mj1 c;
    public long c0;
    public final ccc d;
    public long d0;
    public final zyb e;
    public Handler e0;
    public final zyb f;
    public final te9 g;
    public final ArrayDeque h;
    public byte i;
    public hc3 j;
    public final sz0 k;
    public final sz0 l;
    public ol8 m;
    public s40 n;
    public ej2 o;
    public ej2 p;
    public i30 q;
    public r10 r;
    public gc3 s;
    public i50 t;
    public o00 u;
    public ic3 v;
    public ic3 w;
    public uk8 x;
    public boolean y;
    public long z;

    public jc3(a40 a40Var) {
        int deviceId;
        Context context = (Context) a40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = o00.i;
        this.b = (p17) a40Var.d;
        this.i = (byte) 0;
        this.r = (k50) a40Var.f;
        mj1 mj1Var = new mj1();
        this.c = mj1Var;
        ccc cccVar = new ccc();
        cccVar.m = hic.b;
        this.d = cccVar;
        this.e = new zyb((byte) 1);
        this.f = new zyb((byte) 0);
        this.g = ks5.v(cccVar, mj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new tb0();
        uk8 uk8Var = uk8.d;
        this.w = new ic3(uk8Var, 0L, 0L);
        this.x = uk8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new sz0(this);
        this.l = new sz0(this);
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
            return (int) ((x1f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = hic.a;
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
                                        zf8.d();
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
                            zf8.d();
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
                                    String str2 = hic.a;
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
                            return ro7.e(new af1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            knb.g(ep9.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return vf3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(tb0 tb0Var) {
        if (this.V.equals(tb0Var)) {
            return;
        }
        tb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = tb0Var;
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
        v2f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) hic.b0(hic.T(20L), ((q10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    ej2 ej2Var = this.p;
                    int i4 = ((q10) ej2Var.e).a;
                    int i5 = ej2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = hic.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = hic.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                knb.c();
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
                                            knb.c();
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

    public final void C(uk8 uk8Var) {
        if (E()) {
            this.x = uk8Var;
            x();
            return;
        }
        uk8 uk8Var2 = new uk8(hic.h(uk8Var.a, 0.1f, 8.0f), hic.h(uk8Var.b, 0.1f, 8.0f));
        this.x = uk8Var2;
        ic3 ic3Var = new ic3(uk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ic3Var;
        } else {
            this.w = ic3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ej2 ej2Var = this.p;
        this.q = (i30) ej2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((wxb) ej2Var.g) != wxb.a && ej2Var.h != null) {
                txb txbVar = new txb();
                ej2 ej2Var2 = this.p;
                ((wxb) ej2Var2.g).g(ej2Var2.h, txbVar);
                j2 += txbVar.e;
            }
        }
        i30 i30Var = this.q;
        k30 k30Var = new k30();
        ej2 ej2Var3 = this.p;
        k30Var.b = (wxb) ej2Var3.g;
        k30Var.c = ej2Var3.h;
        k30Var.a = j2;
        l30 a = k30Var.a();
        te9 te9Var = i30Var.a;
        ArrayList arrayList = i30Var.b;
        arrayList.clear();
        i30Var.d = false;
        for (int i = 0; i < te9Var.d; i++) {
            n30 n30Var = (n30) te9Var.get(i);
            n30Var.c(a);
            if (n30Var.isActive()) {
                k30 k30Var2 = new k30();
                long j3 = a.a;
                k30Var2.a = j3;
                k30Var2.b = a.b;
                k30Var2.c = a.c;
                k30Var2.a = n30Var.g(j3);
                a = k30Var2.a();
                arrayList.add(n30Var);
            }
        }
        i30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= i30Var.a(); i2++) {
            i30Var.c[i2] = ((n30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        ej2 ej2Var = this.p;
        return ej2Var != null && ((q10) ej2Var.e).j;
    }

    public final void a(long j) {
        uk8 uk8Var;
        boolean E = E();
        boolean z = false;
        p17 p17Var = this.b;
        if (E) {
            uk8Var = uk8.d;
        } else {
            if (this.Y || !this.p.d()) {
                uk8Var = uk8.d;
            } else {
                int i = ((er4) this.p.c).Q;
                uk8Var = this.x;
                zta ztaVar = (zta) p17Var.d;
                float f = uk8Var.a;
                v2f.f(f > 0.0f);
                if (ztaVar.b != f) {
                    ztaVar.b = f;
                    ztaVar.h = true;
                }
                float f2 = uk8Var.b;
                v2f.f(f2 > 0.0f);
                if (ztaVar.c != f2) {
                    ztaVar.c = f2;
                    ztaVar.h = true;
                }
            }
            this.x = uk8Var;
        }
        uk8 uk8Var2 = uk8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((er4) this.p.c).Q;
            z = this.y;
            ((vqa) p17Var.c).j = z;
        }
        this.y = z;
        this.h.add(new ic3(uk8Var2, Math.max(0L, j), hic.Z(((q10) this.p.e).b, l())));
        D(j);
        s40 s40Var = this.n;
        if (s40Var != null) {
            s40Var.i(this.y);
        }
    }

    public final i50 b(q10 q10Var) {
        try {
            return ((k50) this.r).a(q10Var);
        } catch (o10 e) {
            r40 r40Var = new r40(q10Var.b, q10Var.c, q10Var.a, q10Var.f, (er4) this.p.c, q10Var.e, e);
            s40 s40Var = this.n;
            if (s40Var == null) {
                throw r40Var;
            }
            s40Var.g0(r40Var);
            throw r40Var;
        }
    }

    public final void c(p40 p40Var) {
        int i;
        i30 i30Var;
        er4 er4Var;
        int i2;
        if (this.s == null && this.a != null) {
            gc3 gc3Var = new gc3(this);
            this.s = gc3Var;
            k50 k50Var = (k50) this.r;
            k50Var.f();
            dc6 dc6Var = k50Var.e;
            if (dc6Var == null) {
                dc6Var = new dc6(Thread.currentThread());
                k50Var.e = dc6Var;
            }
            dc6Var.a(gc3Var);
        }
        er4 er4Var2 = p40Var.a;
        String str = er4Var2.t;
        int i3 = er4Var2.N;
        int i4 = er4Var2.Q;
        if ("audio/raw".equals(str)) {
            v2f.f(hic.N(i4));
            int u = hic.u(i4) * i3;
            hs5 hs5Var = new hs5(4);
            hs5Var.d(this.g);
            hs5Var.c(this.e);
            n30[] n30VarArr = (n30[]) this.b.b;
            int length = n30VarArr.length;
            l1f.a(length, n30VarArr);
            hs5Var.e(length);
            System.arraycopy(n30VarArr, 0, hs5Var.a, hs5Var.b, length);
            hs5Var.b += length;
            i30 i30Var2 = new i30(hs5Var.f());
            if (i30Var2.equals(this.q)) {
                i30Var2 = this.q;
            }
            int i5 = er4Var2.R;
            int i6 = er4Var2.S;
            ccc cccVar = this.d;
            cccVar.i = i5;
            cccVar.j = i6;
            this.c.i = p40Var.b;
            j30 j30Var = new j30(er4Var2.P, i3, i4);
            try {
                te9 te9Var = i30Var2.a;
                if (j30Var.equals(j30.e)) {
                    throw new m30(j30Var);
                }
                for (int i7 = 0; i7 < te9Var.d; i7++) {
                    n30 n30Var = (n30) te9Var.get(i7);
                    j30 e = n30Var.e(j30Var);
                    if (n30Var.isActive()) {
                        v2f.p(!e.equals(j30.e));
                        j30Var = e;
                    }
                }
                int i8 = j30Var.b;
                int i9 = j30Var.c;
                dr4 a = er4Var2.a();
                a.P = i9;
                a.O = j30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? er4Var2.O : -1;
                er4 er4Var3 = new er4(a);
                i = u;
                i30Var = i30Var2;
                i2 = hic.u(i9) * i8;
                er4Var = er4Var3;
            } catch (m30 e2) {
                throw new q40(e2, er4Var2);
            }
        } else {
            is5 is5Var = ks5.b;
            i = -1;
            i30Var = new i30(te9.e);
            er4Var = er4Var2;
            i2 = -1;
        }
        m10 i10 = i(er4Var);
        er4 er4Var4 = (er4) i10.a;
        try {
            q10 c = ((k50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new q40("Invalid output encoding (isOffload=" + z + ")", er4Var4);
            }
            if (c.c == 0) {
                throw new q40("Invalid output channel config (isOffload=" + z + ")", er4Var4);
            }
            this.a0 = false;
            wxb wxbVar = p40Var.c;
            t37 t37Var = p40Var.d;
            ej2 ej2Var = new ej2(er4Var2, er4Var, i, i2, c, i30Var, wxbVar, t37Var != null ? t37Var.a : null);
            if (p()) {
                this.o = ej2Var;
            } else {
                this.p = ej2Var;
            }
        } catch (l10 e3) {
            throw new q40(e3, er4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        s40 s40Var;
        s40 s40Var2;
        boolean z;
        sz0 sz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) sz0Var.c) != null) {
            ((k50) ((jc3) sz0Var.d).r).getClass();
            synchronized (i50.s) {
                z = i50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < sz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            sz0Var.c = null;
            sz0Var.a = -9223372036854775807L;
            sz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (s40Var2 = this.n) != null && !g && !this.b0) {
                    s40Var2.A();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            ej2 ej2Var = this.p;
            if (g) {
                if (!ej2Var.d()) {
                    v2f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (ej2Var.d() || remaining2 <= 0) {
                return;
            }
            v2f.p(this.E > 0);
            long b0 = hic.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (k10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((q10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                u40 u40Var = new u40(e.a, (er4) this.p.c, r2);
                s40Var = this.n;
                if (s40Var != null) {
                    s40Var.g0(u40Var);
                }
                if (!z2) {
                    throw u40Var;
                }
                sz0Var.b(u40Var);
                return;
            }
            r2 = false;
            u40 u40Var2 = new u40(e.a, (er4) this.p.c, r2);
            s40Var = this.n;
            if (s40Var != null) {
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
        i30 i30Var = this.q;
        if (i30Var.c() && !i30Var.d) {
            i30Var.d = true;
            ((n30) i30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        d50 d50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ic3(this.x, 0L, 0L);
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
            ej2 ej2Var = this.o;
            if (ej2Var != null) {
                this.p = ej2Var;
                this.o = null;
            }
            i50 i50Var = this.t;
            if (i50Var.e.d.getPlayState() == 3) {
                i50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && i50Var.c()) {
                h50 h50Var = i50Var.h;
                h50Var.getClass();
                h50Var.a();
            }
            if (i >= 24 && (d50Var = i50Var.d) != null) {
                d50Var.b();
                i50Var.d = null;
            }
            AudioTrack audioTrack = i50Var.a;
            dc6 dc6Var = i50Var.i;
            Handler q = hic.q(null);
            synchronized (i50.s) {
                ScheduledExecutorService scheduledExecutorService = i50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new v30((byte) 9));
                    i50.t = scheduledExecutorService;
                }
                i50.u++;
                scheduledExecutorService.schedule(new bw6((Object) audioTrack, (Object) q, (Object) dc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        sz0 sz0Var = this.l;
        sz0Var.c = null;
        sz0Var.a = -9223372036854775807L;
        sz0Var.b = -9223372036854775807L;
        sz0 sz0Var2 = this.k;
        sz0Var2.c = null;
        sz0Var2.a = -9223372036854775807L;
        sz0Var2.b = -9223372036854775807L;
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
            return hic.Z(((q10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = pre.b(((q10) this.p.e).a);
        v2f.p(b != -2147483647);
        return hic.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), hic.Z(((q10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((ic3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (ic3) arrayDeque.remove();
        }
        ic3 ic3Var = this.w;
        long j2 = min - ic3Var.c;
        long D = hic.D(j2, ic3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        p17 p17Var = this.b;
        if (isEmpty) {
            zta ztaVar = (zta) p17Var.d;
            if (ztaVar.isActive()) {
                if (ztaVar.m >= 1024) {
                    long j3 = ztaVar.l;
                    ztaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = ztaVar.g.a;
                    int i2 = ztaVar.f.a;
                    long j4 = ztaVar.m;
                    j2 = i == i2 ? hic.b0(j2, o, j4, RoundingMode.DOWN) : hic.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (ztaVar.b * j2);
                }
            }
            ic3 ic3Var2 = this.w;
            j = ic3Var2.b + j2;
            ic3Var2.d = j2 - D;
        } else {
            ic3 ic3Var3 = this.w;
            j = ic3Var3.b + D + ic3Var3.d;
        }
        long j5 = ((vqa) p17Var.c).l;
        long Z = hic.Z(((q10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = hic.Z(((q10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new ce2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final m10 i(er4 er4Var) {
        m10 m10Var = new m10();
        m10Var.a = er4Var;
        m10Var.b = o00.i;
        m10Var.e = 0;
        m10Var.f = -1;
        m10Var.b = this.u;
        m10Var.d = this.i != 0;
        m10Var.c = this.W;
        m10Var.e = this.T;
        m10Var.g = this.Y;
        m10Var.f = this.X;
        m10 m10Var2 = new m10();
        m10Var2.a = (er4) m10Var.a;
        m10Var2.b = (o00) m10Var.b;
        m10Var2.c = (AudioDeviceInfo) m10Var.c;
        m10Var2.d = m10Var.d;
        m10Var2.e = m10Var.e;
        m10Var2.f = m10Var.f;
        m10Var2.g = m10Var.g;
        return m10Var2;
    }

    public final int j(er4 er4Var) {
        boolean z;
        if (!hic.N(er4Var.Q) || er4Var.Q == 2) {
            z = false;
        } else {
            dr4 a = er4Var.a();
            a.P = 2;
            er4Var = new er4(a);
            z = true;
        }
        byte b = ((k50) this.r).b(i(er4Var)).d;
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
        v2f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    q10 q10Var = (q10) this.p.e;
                    i((er4) this.o.d);
                    if (!((q10) this.o.e).equals(q10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                i50 i50Var = this.t;
                if (i50Var != null && i50Var.c() && ((q10) this.p.e).k) {
                    this.t.e();
                    i50 i50Var2 = this.t;
                    er4 er4Var = (er4) this.p.c;
                    i50Var2.d(er4Var.R, er4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        sz0 sz0Var = this.k;
        if (!p) {
            try {
            } catch (r40 e) {
                if (e.a) {
                    throw e;
                }
                sz0Var.b(e);
                return false;
            }
        }
        sz0Var.c = null;
        sz0Var.a = -9223372036854775807L;
        sz0Var.b = -9223372036854775807L;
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
            v2f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((q10) this.p.e).a, byteBuffer);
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
                ej2 ej2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = hic.Z(((er4) ej2Var.c).P, (ej2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    s40 s40Var = this.n;
                    if (s40Var != null) {
                        StringBuilder o = op8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        s40Var.g0(new t40(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        s40 s40Var2 = this.n;
                        if (s40Var2 != null && j4 != 0) {
                            s40Var2.j0();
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
        i50 i50Var3 = this.t;
        l50 l50Var = i50Var3.e;
        long b = i50Var3.b();
        if (l50Var.v != j2 && b > 0) {
            l50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - l50Var.v >= 200) {
                amd.f("DefaultAudioSink", "Resetting stalled audio output");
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
        i50 i50Var = this.t;
        i50Var.getClass();
        return l > hic.b0(a, (long) i50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        i50 i50Var;
        boolean z;
        sz0 sz0Var = this.k;
        if (((Exception) sz0Var.c) != null) {
            ((k50) ((jc3) sz0Var.d).r).getClass();
            synchronized (i50.s) {
                z = i50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < sz0Var.b) {
                return false;
            }
        }
        try {
            i50Var = b((q10) this.p.e);
        } catch (r40 e) {
            q10 q10Var = (q10) this.p.e;
            int i = q10Var.f;
            boolean N = hic.N(q10Var.a);
            ej2 ej2Var = this.p;
            if (N) {
                b = ((q10) ej2Var.e).b * ej2Var.b;
            } else {
                int i2 = ((er4) ej2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = pre.b(((q10) ej2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            q10 q10Var2 = (q10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(q10Var2.b, q10Var2.c, q10Var2.a));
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
                p10 a = ((q10) this.p.e).a();
                a.f = i;
                q10 q10Var3 = new q10(a);
                try {
                    i50 b2 = b(q10Var3);
                    this.p = this.p.c(q10Var3);
                    i50Var = b2;
                } catch (r40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((q10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = i50Var;
        hc3 hc3Var = new hc3(this, (q10) this.p.e);
        this.j = hc3Var;
        i50Var.i.a(hc3Var);
        if (this.t.c()) {
            ej2 ej2Var2 = this.p;
            if (((q10) ej2Var2.e).k) {
                i50 i50Var2 = this.t;
                er4 er4Var = (er4) ej2Var2.c;
                i50Var2.d(er4Var.R, er4Var.S);
            }
        }
        ol8 ol8Var = this.m;
        if (ol8Var != null) {
            this.t.f(ol8Var);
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
        s40 s40Var = this.n;
        if (s40Var != null) {
            Object obj = this.p.e;
            s40Var.K(new lj5((byte) 14));
            if (z2) {
                this.U = true;
                ej2 ej2Var3 = this.p;
                p10 a2 = ((q10) ej2Var3.e).a();
                a2.h = this.T;
                this.p = ej2Var3.c(new q10(a2));
                ej2 ej2Var4 = this.o;
                if (ej2Var4 != null) {
                    p10 a3 = ((q10) ej2Var4.e).a();
                    a3.h = this.T;
                    this.o = ej2Var4.c(new q10(a3));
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
            i50 i50Var = this.t;
            l50 l50Var = i50Var.e;
            l50Var.e();
            if (l50Var.u == -9223372036854775807L) {
                l50Var.h.a(0);
            }
            l50Var.w = l50Var.a();
            if (!i50Var.j || i50Var.c()) {
                i50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            i50 i50Var = this.t;
            l50 l50Var = i50Var.e;
            if (l50Var.u != -9223372036854775807L) {
                l50Var.b.getClass();
                l50Var.u = hic.T(SystemClock.elapsedRealtime());
            }
            l50Var.j = hic.Z(l50Var.e, l50Var.a());
            l50Var.h.a(0);
            if (!i50Var.j || i50Var.c()) {
                i50Var.a.play();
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
        i50 i50Var = this.t;
        if (i50Var.j) {
            return;
        }
        i50Var.j = true;
        l50 l50Var = i50Var.e;
        long b = i50Var.b();
        l50Var.w = l50Var.a();
        l50Var.b.getClass();
        l50Var.u = hic.T(SystemClock.elapsedRealtime());
        l50Var.x = b;
        i50Var.a.stop();
        i50Var.o = 0;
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
                    i30 i30Var = this.q;
                    if (i30Var.c()) {
                        ByteBuffer byteBuffer3 = i30Var.c[i30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            i30Var.d(n30.a);
                            byteBuffer = i30Var.c[i30Var.a()];
                        }
                    } else {
                        byteBuffer = n30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        i30 i30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (i30Var2.c() && !i30Var2.d) {
                            i30Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        ej2 ej2Var = this.p;
        if (ej2Var != null) {
            ej2 ej2Var2 = this.o;
            if (ej2Var2 != null) {
                this.p = ej2Var2;
                this.o = null;
                ej2Var = ej2Var2;
            }
            try {
                this.p = this.p.c(((k50) this.r).c(i((er4) ej2Var.d)));
            } catch (l10 e) {
                cqa.k(new q40(e, (er4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        is5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((n30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        i30 i30Var = this.q;
        if (i30Var != null) {
            te9 te9Var = i30Var.a;
            for (int i = 0; i < te9Var.d; i++) {
                n30 n30Var = (n30) te9Var.get(i);
                n30Var.c(l30.d);
                n30Var.reset();
            }
            i30Var.b.clear();
            i30Var.c = new ByteBuffer[0];
            j30 j30Var = j30.e;
            i30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            i50 i50Var = this.t;
            uk8 uk8Var = this.x;
            AudioTrack audioTrack = i50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(hic.h(uk8Var.a, 0.1f, 8.0f)).setPitch(hic.h(uk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                amd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            l50 l50Var = i50Var.e;
            l50Var.i = audioTrack.getPlaybackParams().getSpeed();
            l50Var.h.a(0);
            l50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new uk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(r10 r10Var) {
        if (r10Var.equals(this.r)) {
            return;
        }
        ((k50) this.r).d();
        this.r = r10Var;
        gc3 gc3Var = this.s;
        if (gc3Var != null) {
            k50 k50Var = (k50) r10Var;
            k50Var.f();
            dc6 dc6Var = k50Var.e;
            if (dc6Var == null) {
                dc6Var = new dc6(Thread.currentThread());
                k50Var.e = dc6Var;
            }
            dc6Var.a(gc3Var);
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
