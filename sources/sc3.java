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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sc3 implements f50 {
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
    public dc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final j37 b;
    public boolean b0;
    public final vj1 c;
    public long c0;
    public final qec d;
    public long d0;
    public final q1c e;
    public Handler e0;
    public final q1c f;
    public final mh9 g;
    public final ArrayDeque h;
    public byte i;
    public qc3 j;
    public final c01 k;
    public final c01 l;
    public jo8 m;
    public c50 n;
    public mj2 o;
    public mj2 p;
    public s30 q;
    public b20 r;
    public pc3 s;
    public s50 t;
    public y00 u;
    public rc3 v;
    public rc3 w;
    public pn8 x;
    public boolean y;
    public long z;

    public sc3(k40 k40Var) {
        int deviceId;
        Context context = (Context) k40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = y00.i;
        this.b = (j37) k40Var.d;
        this.i = (byte) 0;
        this.r = (u50) k40Var.f;
        vj1 vj1Var = new vj1();
        this.c = vj1Var;
        qec qecVar = new qec();
        qecVar.m = wkc.b;
        this.d = qecVar;
        this.e = new q1c((byte) 1);
        this.f = new q1c((byte) 0);
        this.g = cu5.v(qecVar, vj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new dc0();
        pn8 pn8Var = pn8.d;
        this.w = new rc3(pn8Var, 0L, 0L);
        this.x = pn8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new c01(this);
        this.l = new c01(this);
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
            return (int) ((s4f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = wkc.a;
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
                                        mc8.i();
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
                            mc8.i();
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
                                    String str2 = wkc.a;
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
                            return qq7.e(new kf1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            bqb.d(op9.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return eg3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(dc0 dc0Var) {
        if (this.V.equals(dc0Var)) {
            return;
        }
        dc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = dc0Var;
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
        p5f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) wkc.b0(wkc.T(20L), ((a20) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    mj2 mj2Var = this.p;
                    int i4 = ((a20) mj2Var.e).a;
                    int i5 = mj2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = wkc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = wkc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                bqb.b();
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
                                            bqb.b();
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

    public final void C(pn8 pn8Var) {
        if (E()) {
            this.x = pn8Var;
            x();
            return;
        }
        pn8 pn8Var2 = new pn8(wkc.h(pn8Var.a, 0.1f, 8.0f), wkc.h(pn8Var.b, 0.1f, 8.0f));
        this.x = pn8Var2;
        rc3 rc3Var = new rc3(pn8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = rc3Var;
        } else {
            this.w = rc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        mj2 mj2Var = this.p;
        this.q = (s30) mj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((o0c) mj2Var.g) != o0c.a && mj2Var.h != null) {
                l0c l0cVar = new l0c();
                mj2 mj2Var2 = this.p;
                ((o0c) mj2Var2.g).g(mj2Var2.h, l0cVar);
                j2 += l0cVar.e;
            }
        }
        s30 s30Var = this.q;
        u30 u30Var = new u30();
        mj2 mj2Var3 = this.p;
        u30Var.b = (o0c) mj2Var3.g;
        u30Var.c = mj2Var3.h;
        u30Var.a = j2;
        v30 a = u30Var.a();
        mh9 mh9Var = s30Var.a;
        ArrayList arrayList = s30Var.b;
        arrayList.clear();
        s30Var.d = false;
        for (int i = 0; i < mh9Var.d; i++) {
            x30 x30Var = (x30) mh9Var.get(i);
            x30Var.c(a);
            if (x30Var.isActive()) {
                u30 u30Var2 = new u30();
                long j3 = a.a;
                u30Var2.a = j3;
                u30Var2.b = a.b;
                u30Var2.c = a.c;
                u30Var2.a = x30Var.g(j3);
                a = u30Var2.a();
                arrayList.add(x30Var);
            }
        }
        s30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= s30Var.a(); i2++) {
            s30Var.c[i2] = ((x30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        mj2 mj2Var = this.p;
        return mj2Var != null && ((a20) mj2Var.e).j;
    }

    public final void a(long j) {
        pn8 pn8Var;
        boolean E = E();
        boolean z = false;
        j37 j37Var = this.b;
        if (E) {
            pn8Var = pn8.d;
        } else {
            if (this.Y || !this.p.d()) {
                pn8Var = pn8.d;
            } else {
                int i = ((ur4) this.p.c).Q;
                pn8Var = this.x;
                qwa qwaVar = (qwa) j37Var.d;
                float f = pn8Var.a;
                p5f.f(f > 0.0f);
                if (qwaVar.b != f) {
                    qwaVar.b = f;
                    qwaVar.h = true;
                }
                float f2 = pn8Var.b;
                p5f.f(f2 > 0.0f);
                if (qwaVar.c != f2) {
                    qwaVar.c = f2;
                    qwaVar.h = true;
                }
            }
            this.x = pn8Var;
        }
        pn8 pn8Var2 = pn8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ur4) this.p.c).Q;
            z = this.y;
            ((kta) j37Var.c).j = z;
        }
        this.y = z;
        this.h.add(new rc3(pn8Var2, Math.max(0L, j), wkc.Z(((a20) this.p.e).b, l())));
        D(j);
        c50 c50Var = this.n;
        if (c50Var != null) {
            c50Var.h(this.y);
        }
    }

    public final s50 b(a20 a20Var) {
        try {
            return ((u50) this.r).a(a20Var);
        } catch (y10 e) {
            b50 b50Var = new b50(a20Var.b, a20Var.c, a20Var.a, a20Var.f, (ur4) this.p.c, a20Var.e, e);
            c50 c50Var = this.n;
            if (c50Var == null) {
                throw b50Var;
            }
            c50Var.n0(b50Var);
            throw b50Var;
        }
    }

    public final void c(z40 z40Var) {
        int i;
        s30 s30Var;
        ur4 ur4Var;
        int i2;
        if (this.s == null && this.a != null) {
            pc3 pc3Var = new pc3(this);
            this.s = pc3Var;
            u50 u50Var = (u50) this.r;
            u50Var.f();
            xd6 xd6Var = u50Var.e;
            if (xd6Var == null) {
                xd6Var = new xd6(Thread.currentThread());
                u50Var.e = xd6Var;
            }
            xd6Var.a(pc3Var);
        }
        ur4 ur4Var2 = z40Var.a;
        String str = ur4Var2.t;
        int i3 = ur4Var2.N;
        int i4 = ur4Var2.Q;
        if ("audio/raw".equals(str)) {
            p5f.f(wkc.N(i4));
            int u = wkc.u(i4) * i3;
            zt5 zt5Var = new zt5(4);
            zt5Var.d(this.g);
            zt5Var.c(this.e);
            x30[] x30VarArr = (x30[]) this.b.b;
            int length = x30VarArr.length;
            e4f.a(length, x30VarArr);
            zt5Var.e(length);
            System.arraycopy(x30VarArr, 0, zt5Var.a, zt5Var.b, length);
            zt5Var.b += length;
            s30 s30Var2 = new s30(zt5Var.f());
            if (s30Var2.equals(this.q)) {
                s30Var2 = this.q;
            }
            int i5 = ur4Var2.R;
            int i6 = ur4Var2.S;
            qec qecVar = this.d;
            qecVar.i = i5;
            qecVar.j = i6;
            this.c.i = z40Var.b;
            t30 t30Var = new t30(ur4Var2.P, i3, i4);
            try {
                mh9 mh9Var = s30Var2.a;
                if (t30Var.equals(t30.e)) {
                    throw new w30(t30Var);
                }
                for (int i7 = 0; i7 < mh9Var.d; i7++) {
                    x30 x30Var = (x30) mh9Var.get(i7);
                    t30 e = x30Var.e(t30Var);
                    if (x30Var.isActive()) {
                        p5f.p(!e.equals(t30.e));
                        t30Var = e;
                    }
                }
                int i8 = t30Var.b;
                int i9 = t30Var.c;
                tr4 a = ur4Var2.a();
                a.P = i9;
                a.O = t30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? ur4Var2.O : -1;
                ur4 ur4Var3 = new ur4(a);
                i = u;
                s30Var = s30Var2;
                i2 = wkc.u(i9) * i8;
                ur4Var = ur4Var3;
            } catch (w30 e2) {
                throw new a50(e2, ur4Var2);
            }
        } else {
            au5 au5Var = cu5.b;
            i = -1;
            s30Var = new s30(mh9.e);
            ur4Var = ur4Var2;
            i2 = -1;
        }
        w10 i10 = i(ur4Var);
        ur4 ur4Var4 = (ur4) i10.a;
        try {
            a20 c = ((u50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new a50("Invalid output encoding (isOffload=" + z + ")", ur4Var4);
            }
            if (c.c == 0) {
                throw new a50("Invalid output channel config (isOffload=" + z + ")", ur4Var4);
            }
            this.a0 = false;
            o0c o0cVar = z40Var.c;
            n57 n57Var = z40Var.d;
            mj2 mj2Var = new mj2(ur4Var2, ur4Var, i, i2, c, s30Var, o0cVar, n57Var != null ? n57Var.a : null);
            if (p()) {
                this.o = mj2Var;
            } else {
                this.p = mj2Var;
            }
        } catch (v10 e3) {
            throw new a50(e3, ur4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        c50 c50Var;
        c50 c50Var2;
        boolean z;
        c01 c01Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) c01Var.c) != null) {
            ((u50) ((sc3) c01Var.d).r).getClass();
            synchronized (s50.s) {
                z = s50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < c01Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            c01Var.c = null;
            c01Var.a = -9223372036854775807L;
            c01Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (c50Var2 = this.n) != null && !g && !this.b0) {
                    c50Var2.H();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            mj2 mj2Var = this.p;
            if (g) {
                if (!mj2Var.d()) {
                    p5f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (mj2Var.d() || remaining2 <= 0) {
                return;
            }
            p5f.p(this.E > 0);
            long b0 = wkc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (u10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((a20) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                e50 e50Var = new e50(e.a, (ur4) this.p.c, r2);
                c50Var = this.n;
                if (c50Var != null) {
                    c50Var.n0(e50Var);
                }
                if (!z2) {
                    throw e50Var;
                }
                c01Var.b(e50Var);
                return;
            }
            r2 = false;
            e50 e50Var2 = new e50(e.a, (ur4) this.p.c, r2);
            c50Var = this.n;
            if (c50Var != null) {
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
        s30 s30Var = this.q;
        if (s30Var.c() && !s30Var.d) {
            s30Var.d = true;
            ((x30) s30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        n50 n50Var;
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
            mj2 mj2Var = this.o;
            if (mj2Var != null) {
                this.p = mj2Var;
                this.o = null;
            }
            s50 s50Var = this.t;
            if (s50Var.e.d.getPlayState() == 3) {
                s50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && s50Var.c()) {
                r50 r50Var = s50Var.h;
                r50Var.getClass();
                r50Var.a();
            }
            if (i >= 24 && (n50Var = s50Var.d) != null) {
                n50Var.b();
                s50Var.d = null;
            }
            AudioTrack audioTrack = s50Var.a;
            xd6 xd6Var = s50Var.i;
            Handler q = wkc.q(null);
            synchronized (s50.s) {
                ScheduledExecutorService scheduledExecutorService = s50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new g40((byte) 9));
                    s50.t = scheduledExecutorService;
                }
                s50.u++;
                scheduledExecutorService.schedule(new wx6((Object) audioTrack, (Object) q, (Object) xd6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        c01 c01Var = this.l;
        c01Var.c = null;
        c01Var.a = -9223372036854775807L;
        c01Var.b = -9223372036854775807L;
        c01 c01Var2 = this.k;
        c01Var2.c = null;
        c01Var2.a = -9223372036854775807L;
        c01Var2.b = -9223372036854775807L;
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
            return wkc.Z(((a20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = due.b(((a20) this.p.e).a);
        p5f.p(b != -2147483647);
        return wkc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), wkc.Z(((a20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((rc3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (rc3) arrayDeque.remove();
        }
        rc3 rc3Var = this.w;
        long j2 = min - rc3Var.c;
        long D = wkc.D(j2, rc3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        j37 j37Var = this.b;
        if (isEmpty) {
            qwa qwaVar = (qwa) j37Var.d;
            if (qwaVar.isActive()) {
                if (qwaVar.m >= 1024) {
                    long j3 = qwaVar.l;
                    qwaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = qwaVar.g.a;
                    int i2 = qwaVar.f.a;
                    long j4 = qwaVar.m;
                    j2 = i == i2 ? wkc.b0(j2, o, j4, RoundingMode.DOWN) : wkc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (qwaVar.b * j2);
                }
            }
            rc3 rc3Var2 = this.w;
            j = rc3Var2.b + j2;
            rc3Var2.d = j2 - D;
        } else {
            rc3 rc3Var3 = this.w;
            j = rc3Var3.b + D + rc3Var3.d;
        }
        long j5 = ((kta) j37Var.c).l;
        long Z = wkc.Z(((a20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = wkc.Z(((a20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new ab2(this, (byte) 29), 100L);
        }
        return Z;
    }

    public final w10 i(ur4 ur4Var) {
        w10 w10Var = new w10();
        w10Var.a = ur4Var;
        w10Var.b = y00.i;
        w10Var.e = 0;
        w10Var.f = -1;
        w10Var.b = this.u;
        w10Var.d = this.i != 0;
        w10Var.c = this.W;
        w10Var.e = this.T;
        w10Var.g = this.Y;
        w10Var.f = this.X;
        w10 w10Var2 = new w10();
        w10Var2.a = (ur4) w10Var.a;
        w10Var2.b = (y00) w10Var.b;
        w10Var2.c = (AudioDeviceInfo) w10Var.c;
        w10Var2.d = w10Var.d;
        w10Var2.e = w10Var.e;
        w10Var2.f = w10Var.f;
        w10Var2.g = w10Var.g;
        return w10Var2;
    }

    public final int j(ur4 ur4Var) {
        boolean z;
        if (!wkc.N(ur4Var.Q) || ur4Var.Q == 2) {
            z = false;
        } else {
            tr4 a = ur4Var.a();
            a.P = 2;
            ur4Var = new ur4(a);
            z = true;
        }
        byte b = ((u50) this.r).b(i(ur4Var)).d;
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
        p5f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    a20 a20Var = (a20) this.p.e;
                    i((ur4) this.o.d);
                    if (!((a20) this.o.e).equals(a20Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                s50 s50Var = this.t;
                if (s50Var != null && s50Var.c() && ((a20) this.p.e).k) {
                    this.t.e();
                    s50 s50Var2 = this.t;
                    ur4 ur4Var = (ur4) this.p.c;
                    s50Var2.d(ur4Var.R, ur4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        c01 c01Var = this.k;
        if (!p) {
            try {
            } catch (b50 e) {
                if (e.a) {
                    throw e;
                }
                c01Var.b(e);
                return false;
            }
        }
        c01Var.c = null;
        c01Var.a = -9223372036854775807L;
        c01Var.b = -9223372036854775807L;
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
            p5f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((a20) this.p.e).a, byteBuffer);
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
                mj2 mj2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = wkc.Z(((ur4) mj2Var.c).P, (mj2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    c50 c50Var = this.n;
                    if (c50Var != null) {
                        StringBuilder o = js8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        c50Var.n0(new d50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        c50 c50Var2 = this.n;
                        if (c50Var2 != null && j4 != 0) {
                            c50Var2.r0();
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
        s50 s50Var3 = this.t;
        v50 v50Var = s50Var3.e;
        long b = s50Var3.b();
        if (v50Var.v != j2 && b > 0) {
            v50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - v50Var.v >= 200) {
                ood.f("DefaultAudioSink", "Resetting stalled audio output");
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
        s50 s50Var = this.t;
        s50Var.getClass();
        return l > wkc.b0(a, (long) s50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        s50 s50Var;
        boolean z;
        c01 c01Var = this.k;
        if (((Exception) c01Var.c) != null) {
            ((u50) ((sc3) c01Var.d).r).getClass();
            synchronized (s50.s) {
                z = s50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < c01Var.b) {
                return false;
            }
        }
        try {
            s50Var = b((a20) this.p.e);
        } catch (b50 e) {
            a20 a20Var = (a20) this.p.e;
            int i = a20Var.f;
            boolean N = wkc.N(a20Var.a);
            mj2 mj2Var = this.p;
            if (N) {
                b = ((a20) mj2Var.e).b * mj2Var.b;
            } else {
                int i2 = ((ur4) mj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = due.b(((a20) mj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            a20 a20Var2 = (a20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(a20Var2.b, a20Var2.c, a20Var2.a));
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
                z10 a = ((a20) this.p.e).a();
                a.f = i;
                a20 a20Var3 = new a20(a);
                try {
                    s50 b2 = b(a20Var3);
                    this.p = this.p.c(a20Var3);
                    s50Var = b2;
                } catch (b50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((a20) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = s50Var;
        qc3 qc3Var = new qc3(this, (a20) this.p.e);
        this.j = qc3Var;
        s50Var.i.a(qc3Var);
        if (this.t.c()) {
            mj2 mj2Var2 = this.p;
            if (((a20) mj2Var2.e).k) {
                s50 s50Var2 = this.t;
                ur4 ur4Var = (ur4) mj2Var2.c;
                s50Var2.d(ur4Var.R, ur4Var.S);
            }
        }
        jo8 jo8Var = this.m;
        if (jo8Var != null) {
            this.t.f(jo8Var);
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
        c50 c50Var = this.n;
        if (c50Var != null) {
            Object obj = this.p.e;
            c50Var.R(new dl5((byte) 14));
            if (z2) {
                this.U = true;
                mj2 mj2Var3 = this.p;
                z10 a2 = ((a20) mj2Var3.e).a();
                a2.h = this.T;
                this.p = mj2Var3.c(new a20(a2));
                mj2 mj2Var4 = this.o;
                if (mj2Var4 != null) {
                    z10 a3 = ((a20) mj2Var4.e).a();
                    a3.h = this.T;
                    this.o = mj2Var4.c(new a20(a3));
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
            s50 s50Var = this.t;
            v50 v50Var = s50Var.e;
            v50Var.e();
            if (v50Var.u == -9223372036854775807L) {
                v50Var.h.a(0);
            }
            v50Var.w = v50Var.a();
            if (!s50Var.j || s50Var.c()) {
                s50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            s50 s50Var = this.t;
            v50 v50Var = s50Var.e;
            if (v50Var.u != -9223372036854775807L) {
                v50Var.b.getClass();
                v50Var.u = wkc.T(SystemClock.elapsedRealtime());
            }
            v50Var.j = wkc.Z(v50Var.e, v50Var.a());
            v50Var.h.a(0);
            if (!s50Var.j || s50Var.c()) {
                s50Var.a.play();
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
        s50 s50Var = this.t;
        if (s50Var.j) {
            return;
        }
        s50Var.j = true;
        v50 v50Var = s50Var.e;
        long b = s50Var.b();
        v50Var.w = v50Var.a();
        v50Var.b.getClass();
        v50Var.u = wkc.T(SystemClock.elapsedRealtime());
        v50Var.x = b;
        s50Var.a.stop();
        s50Var.o = 0;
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
                    s30 s30Var = this.q;
                    if (s30Var.c()) {
                        ByteBuffer byteBuffer3 = s30Var.c[s30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            s30Var.d(x30.a);
                            byteBuffer = s30Var.c[s30Var.a()];
                        }
                    } else {
                        byteBuffer = x30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        s30 s30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (s30Var2.c() && !s30Var2.d) {
                            s30Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        mj2 mj2Var = this.p;
        if (mj2Var != null) {
            mj2 mj2Var2 = this.o;
            if (mj2Var2 != null) {
                this.p = mj2Var2;
                this.o = null;
                mj2Var = mj2Var2;
            }
            try {
                this.p = this.p.c(((u50) this.r).c(i((ur4) mj2Var.d)));
            } catch (v10 e) {
                zma.k(new a50(e, (ur4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        au5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((x30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        s30 s30Var = this.q;
        if (s30Var != null) {
            mh9 mh9Var = s30Var.a;
            for (int i = 0; i < mh9Var.d; i++) {
                x30 x30Var = (x30) mh9Var.get(i);
                x30Var.c(v30.d);
                x30Var.reset();
            }
            s30Var.b.clear();
            s30Var.c = new ByteBuffer[0];
            t30 t30Var = t30.e;
            s30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            s50 s50Var = this.t;
            pn8 pn8Var = this.x;
            AudioTrack audioTrack = s50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(wkc.h(pn8Var.a, 0.1f, 8.0f)).setPitch(wkc.h(pn8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                ood.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            v50 v50Var = s50Var.e;
            v50Var.i = audioTrack.getPlaybackParams().getSpeed();
            v50Var.h.a(0);
            v50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new pn8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(b20 b20Var) {
        if (b20Var.equals(this.r)) {
            return;
        }
        ((u50) this.r).d();
        this.r = b20Var;
        pc3 pc3Var = this.s;
        if (pc3Var != null) {
            u50 u50Var = (u50) b20Var;
            u50Var.f();
            xd6 xd6Var = u50Var.e;
            if (xd6Var == null) {
                xd6Var = new xd6(Thread.currentThread());
                u50Var.e = xd6Var;
            }
            xd6Var.a(pc3Var);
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
