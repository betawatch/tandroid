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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ed3 implements g50 {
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
    public ec0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final s37 b;
    public boolean b0;
    public final wj1 c;
    public long c0;
    public final egc d;
    public long d0;
    public final c3c e;
    public Handler e0;
    public final c3c f;
    public final fi9 g;
    public final ArrayDeque h;
    public byte i;
    public cd3 j;
    public final c01 k;
    public final c01 l;
    public zo8 m;
    public d50 n;
    public yj2 o;
    public yj2 p;
    public r30 q;
    public a20 r;
    public bd3 s;
    public t50 t;
    public y00 u;
    public dd3 v;
    public dd3 w;
    public fo8 x;
    public boolean y;
    public long z;

    public ed3(k40 k40Var) {
        int deviceId;
        Context context = (Context) k40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = y00.i;
        this.b = (s37) k40Var.d;
        this.i = (byte) 0;
        this.r = (v50) k40Var.f;
        wj1 wj1Var = new wj1();
        this.c = wj1Var;
        egc egcVar = new egc();
        egcVar.m = gmc.b;
        this.d = egcVar;
        this.e = new c3c((byte) 1);
        this.f = new c3c((byte) 0);
        this.g = wu5.v(egcVar, wj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new ec0();
        fo8 fo8Var = fo8.d;
        this.w = new dd3(fo8Var, 0L, 0L);
        this.x = fo8Var;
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
            return (int) ((d6f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = gmc.a;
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
                                        fd8.h();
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
                            fd8.h();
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
                                    String str2 = gmc.a;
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
                            return zq7.e(new nf1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            irb.b(ms9.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return qg3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(ec0 ec0Var) {
        if (this.V.equals(ec0Var)) {
            return;
        }
        ec0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = ec0Var;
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
        a7f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) gmc.b0(gmc.T(20L), ((z10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    yj2 yj2Var = this.p;
                    int i4 = ((z10) yj2Var.e).a;
                    int i5 = yj2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = gmc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = gmc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                irb.a();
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
                                            irb.a();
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

    public final void C(fo8 fo8Var) {
        if (E()) {
            this.x = fo8Var;
            x();
            return;
        }
        fo8 fo8Var2 = new fo8(gmc.h(fo8Var.a, 0.1f, 8.0f), gmc.h(fo8Var.b, 0.1f, 8.0f));
        this.x = fo8Var2;
        dd3 dd3Var = new dd3(fo8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = dd3Var;
        } else {
            this.w = dd3Var;
        }
    }

    public final void D(long j) {
        long j2;
        yj2 yj2Var = this.p;
        this.q = (r30) yj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((a2c) yj2Var.g) != a2c.a && yj2Var.h != null) {
                x1c x1cVar = new x1c();
                yj2 yj2Var2 = this.p;
                ((a2c) yj2Var2.g).g(yj2Var2.h, x1cVar);
                j2 += x1cVar.e;
            }
        }
        r30 r30Var = this.q;
        t30 t30Var = new t30();
        yj2 yj2Var3 = this.p;
        t30Var.b = (a2c) yj2Var3.g;
        t30Var.c = yj2Var3.h;
        t30Var.a = j2;
        u30 a = t30Var.a();
        fi9 fi9Var = r30Var.a;
        ArrayList arrayList = r30Var.b;
        arrayList.clear();
        r30Var.d = false;
        for (int i = 0; i < fi9Var.d; i++) {
            w30 w30Var = (w30) fi9Var.get(i);
            w30Var.c(a);
            if (w30Var.isActive()) {
                t30 t30Var2 = new t30();
                long j3 = a.a;
                t30Var2.a = j3;
                t30Var2.b = a.b;
                t30Var2.c = a.c;
                t30Var2.a = w30Var.g(j3);
                a = t30Var2.a();
                arrayList.add(w30Var);
            }
        }
        r30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= r30Var.a(); i2++) {
            r30Var.c[i2] = ((w30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        yj2 yj2Var = this.p;
        return yj2Var != null && ((z10) yj2Var.e).j;
    }

    public final void a(long j) {
        fo8 fo8Var;
        boolean E = E();
        boolean z = false;
        s37 s37Var = this.b;
        if (E) {
            fo8Var = fo8.d;
        } else {
            if (this.Y || !this.p.d()) {
                fo8Var = fo8.d;
            } else {
                int i = ((fs4) this.p.c).Q;
                fo8Var = this.x;
                txa txaVar = (txa) s37Var.d;
                float f = fo8Var.a;
                a7f.f(f > 0.0f);
                if (txaVar.b != f) {
                    txaVar.b = f;
                    txaVar.h = true;
                }
                float f2 = fo8Var.b;
                a7f.f(f2 > 0.0f);
                if (txaVar.c != f2) {
                    txaVar.c = f2;
                    txaVar.h = true;
                }
            }
            this.x = fo8Var;
        }
        fo8 fo8Var2 = fo8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((fs4) this.p.c).Q;
            z = this.y;
            ((mua) s37Var.c).j = z;
        }
        this.y = z;
        this.h.add(new dd3(fo8Var2, Math.max(0L, j), gmc.Z(((z10) this.p.e).b, l())));
        D(j);
        d50 d50Var = this.n;
        if (d50Var != null) {
            d50Var.j(this.y);
        }
    }

    public final t50 b(z10 z10Var) {
        try {
            return ((v50) this.r).a(z10Var);
        } catch (x10 e) {
            c50 c50Var = new c50(z10Var.b, z10Var.c, z10Var.a, z10Var.f, (fs4) this.p.c, z10Var.e, e);
            d50 d50Var = this.n;
            if (d50Var == null) {
                throw c50Var;
            }
            d50Var.x1(c50Var);
            throw c50Var;
        }
    }

    public final void c(a50 a50Var) {
        int i;
        r30 r30Var;
        fs4 fs4Var;
        int i2;
        if (this.s == null && this.a != null) {
            bd3 bd3Var = new bd3(this);
            this.s = bd3Var;
            v50 v50Var = (v50) this.r;
            v50Var.f();
            se6 se6Var = v50Var.e;
            if (se6Var == null) {
                se6Var = new se6(Thread.currentThread());
                v50Var.e = se6Var;
            }
            se6Var.a(bd3Var);
        }
        fs4 fs4Var2 = a50Var.a;
        String str = fs4Var2.t;
        int i3 = fs4Var2.N;
        int i4 = fs4Var2.Q;
        if ("audio/raw".equals(str)) {
            a7f.f(gmc.N(i4));
            int u = gmc.u(i4) * i3;
            tu5 tu5Var = new tu5(4);
            tu5Var.d(this.g);
            tu5Var.c(this.e);
            w30[] w30VarArr = (w30[]) this.b.b;
            int length = w30VarArr.length;
            r5f.a(length, w30VarArr);
            tu5Var.e(length);
            System.arraycopy(w30VarArr, 0, tu5Var.a, tu5Var.b, length);
            tu5Var.b += length;
            r30 r30Var2 = new r30(tu5Var.f());
            if (r30Var2.equals(this.q)) {
                r30Var2 = this.q;
            }
            int i5 = fs4Var2.R;
            int i6 = fs4Var2.S;
            egc egcVar = this.d;
            egcVar.i = i5;
            egcVar.j = i6;
            this.c.i = a50Var.b;
            s30 s30Var = new s30(fs4Var2.P, i3, i4);
            try {
                fi9 fi9Var = r30Var2.a;
                if (s30Var.equals(s30.e)) {
                    throw new v30(s30Var);
                }
                for (int i7 = 0; i7 < fi9Var.d; i7++) {
                    w30 w30Var = (w30) fi9Var.get(i7);
                    s30 e = w30Var.e(s30Var);
                    if (w30Var.isActive()) {
                        a7f.p(!e.equals(s30.e));
                        s30Var = e;
                    }
                }
                int i8 = s30Var.b;
                int i9 = s30Var.c;
                es4 a = fs4Var2.a();
                a.P = i9;
                a.O = s30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? fs4Var2.O : -1;
                fs4 fs4Var3 = new fs4(a);
                i = u;
                r30Var = r30Var2;
                i2 = gmc.u(i9) * i8;
                fs4Var = fs4Var3;
            } catch (v30 e2) {
                throw new b50(e2, fs4Var2);
            }
        } else {
            uu5 uu5Var = wu5.b;
            i = -1;
            r30Var = new r30(fi9.e);
            fs4Var = fs4Var2;
            i2 = -1;
        }
        v10 i10 = i(fs4Var);
        fs4 fs4Var4 = (fs4) i10.a;
        try {
            z10 c = ((v50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new b50("Invalid output encoding (isOffload=" + z + ")", fs4Var4);
            }
            if (c.c == 0) {
                throw new b50("Invalid output channel config (isOffload=" + z + ")", fs4Var4);
            }
            this.a0 = false;
            a2c a2cVar = a50Var.c;
            w57 w57Var = a50Var.d;
            yj2 yj2Var = new yj2(fs4Var2, fs4Var, i, i2, c, r30Var, a2cVar, w57Var != null ? w57Var.a : null);
            if (p()) {
                this.o = yj2Var;
            } else {
                this.p = yj2Var;
            }
        } catch (u10 e3) {
            throw new b50(e3, fs4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        d50 d50Var;
        d50 d50Var2;
        boolean z;
        c01 c01Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) c01Var.c) != null) {
            ((v50) ((ed3) c01Var.d).r).getClass();
            synchronized (t50.s) {
                z = t50.u > 0;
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
                if (this.R && (d50Var2 = this.n) != null && !g && !this.b0) {
                    d50Var2.O();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            yj2 yj2Var = this.p;
            if (g) {
                if (!yj2Var.d()) {
                    a7f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (yj2Var.d() || remaining2 <= 0) {
                return;
            }
            a7f.p(this.E > 0);
            long b0 = gmc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (t10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((z10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                f50 f50Var = new f50(e.a, (fs4) this.p.c, r2);
                d50Var = this.n;
                if (d50Var != null) {
                    d50Var.x1(f50Var);
                }
                if (!z2) {
                    throw f50Var;
                }
                c01Var.b(f50Var);
                return;
            }
            r2 = false;
            f50 f50Var2 = new f50(e.a, (fs4) this.p.c, r2);
            d50Var = this.n;
            if (d50Var != null) {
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
        r30 r30Var = this.q;
        if (r30Var.c() && !r30Var.d) {
            r30Var.d = true;
            ((w30) r30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        o50 o50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new dd3(this.x, 0L, 0L);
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
            yj2 yj2Var = this.o;
            if (yj2Var != null) {
                this.p = yj2Var;
                this.o = null;
            }
            t50 t50Var = this.t;
            if (t50Var.e.d.getPlayState() == 3) {
                t50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && t50Var.c()) {
                s50 s50Var = t50Var.h;
                s50Var.getClass();
                s50Var.a();
            }
            if (i >= 24 && (o50Var = t50Var.d) != null) {
                o50Var.b();
                t50Var.d = null;
            }
            AudioTrack audioTrack = t50Var.a;
            se6 se6Var = t50Var.i;
            Handler q = gmc.q(null);
            synchronized (t50.s) {
                ScheduledExecutorService scheduledExecutorService = t50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new g40((byte) 9));
                    t50.t = scheduledExecutorService;
                }
                t50.u++;
                scheduledExecutorService.schedule(new fy6((Object) audioTrack, (Object) q, (Object) se6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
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
            return gmc.Z(((z10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = tve.b(((z10) this.p.e).a);
        a7f.p(b != -2147483647);
        return gmc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), gmc.Z(((z10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((dd3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (dd3) arrayDeque.remove();
        }
        dd3 dd3Var = this.w;
        long j2 = min - dd3Var.c;
        long D = gmc.D(j2, dd3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        s37 s37Var = this.b;
        if (isEmpty) {
            txa txaVar = (txa) s37Var.d;
            if (txaVar.isActive()) {
                if (txaVar.m >= 1024) {
                    long j3 = txaVar.l;
                    txaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = txaVar.g.a;
                    int i2 = txaVar.f.a;
                    long j4 = txaVar.m;
                    j2 = i == i2 ? gmc.b0(j2, o, j4, RoundingMode.DOWN) : gmc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (txaVar.b * j2);
                }
            }
            dd3 dd3Var2 = this.w;
            j = dd3Var2.b + j2;
            dd3Var2.d = j2 - D;
        } else {
            dd3 dd3Var3 = this.w;
            j = dd3Var3.b + D + dd3Var3.d;
        }
        long j5 = ((mua) s37Var.c).l;
        long Z = gmc.Z(((z10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = gmc.Z(((z10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new pe2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final v10 i(fs4 fs4Var) {
        v10 v10Var = new v10();
        v10Var.a = fs4Var;
        v10Var.b = y00.i;
        v10Var.e = 0;
        v10Var.f = -1;
        v10Var.b = this.u;
        v10Var.d = this.i != 0;
        v10Var.c = this.W;
        v10Var.e = this.T;
        v10Var.g = this.Y;
        v10Var.f = this.X;
        v10 v10Var2 = new v10();
        v10Var2.a = (fs4) v10Var.a;
        v10Var2.b = (y00) v10Var.b;
        v10Var2.c = (AudioDeviceInfo) v10Var.c;
        v10Var2.d = v10Var.d;
        v10Var2.e = v10Var.e;
        v10Var2.f = v10Var.f;
        v10Var2.g = v10Var.g;
        return v10Var2;
    }

    public final int j(fs4 fs4Var) {
        boolean z;
        if (!gmc.N(fs4Var.Q) || fs4Var.Q == 2) {
            z = false;
        } else {
            es4 a = fs4Var.a();
            a.P = 2;
            fs4Var = new fs4(a);
            z = true;
        }
        byte b = ((v50) this.r).b(i(fs4Var)).d;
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
        a7f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    z10 z10Var = (z10) this.p.e;
                    i((fs4) this.o.d);
                    if (!((z10) this.o.e).equals(z10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                t50 t50Var = this.t;
                if (t50Var != null && t50Var.c() && ((z10) this.p.e).k) {
                    this.t.e();
                    t50 t50Var2 = this.t;
                    fs4 fs4Var = (fs4) this.p.c;
                    t50Var2.d(fs4Var.R, fs4Var.S);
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
            } catch (c50 e) {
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
            a7f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((z10) this.p.e).a, byteBuffer);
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
                yj2 yj2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = gmc.Z(((fs4) yj2Var.c).P, (yj2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    d50 d50Var = this.n;
                    if (d50Var != null) {
                        StringBuilder o = zs8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        d50Var.x1(new e50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        d50 d50Var2 = this.n;
                        if (d50Var2 != null && j4 != 0) {
                            d50Var2.F1();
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
        t50 t50Var3 = this.t;
        w50 w50Var = t50Var3.e;
        long b = t50Var3.b();
        if (w50Var.v != j2 && b > 0) {
            w50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - w50Var.v >= 200) {
                zpd.f("DefaultAudioSink", "Resetting stalled audio output");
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
        t50 t50Var = this.t;
        t50Var.getClass();
        return l > gmc.b0(a, (long) t50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        t50 t50Var;
        boolean z;
        c01 c01Var = this.k;
        if (((Exception) c01Var.c) != null) {
            ((v50) ((ed3) c01Var.d).r).getClass();
            synchronized (t50.s) {
                z = t50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < c01Var.b) {
                return false;
            }
        }
        try {
            t50Var = b((z10) this.p.e);
        } catch (c50 e) {
            z10 z10Var = (z10) this.p.e;
            int i = z10Var.f;
            boolean N = gmc.N(z10Var.a);
            yj2 yj2Var = this.p;
            if (N) {
                b = ((z10) yj2Var.e).b * yj2Var.b;
            } else {
                int i2 = ((fs4) yj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = tve.b(((z10) yj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            z10 z10Var2 = (z10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(z10Var2.b, z10Var2.c, z10Var2.a));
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
                y10 a = ((z10) this.p.e).a();
                a.f = i;
                z10 z10Var3 = new z10(a);
                try {
                    t50 b2 = b(z10Var3);
                    this.p = this.p.c(z10Var3);
                    t50Var = b2;
                } catch (c50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((z10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = t50Var;
        cd3 cd3Var = new cd3(this, (z10) this.p.e);
        this.j = cd3Var;
        t50Var.i.a(cd3Var);
        if (this.t.c()) {
            yj2 yj2Var2 = this.p;
            if (((z10) yj2Var2.e).k) {
                t50 t50Var2 = this.t;
                fs4 fs4Var = (fs4) yj2Var2.c;
                t50Var2.d(fs4Var.R, fs4Var.S);
            }
        }
        zo8 zo8Var = this.m;
        if (zo8Var != null) {
            this.t.f(zo8Var);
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
        d50 d50Var = this.n;
        if (d50Var != null) {
            Object obj = this.p.e;
            d50Var.v0(new xl5((byte) 14));
            if (z2) {
                this.U = true;
                yj2 yj2Var3 = this.p;
                y10 a2 = ((z10) yj2Var3.e).a();
                a2.h = this.T;
                this.p = yj2Var3.c(new z10(a2));
                yj2 yj2Var4 = this.o;
                if (yj2Var4 != null) {
                    y10 a3 = ((z10) yj2Var4.e).a();
                    a3.h = this.T;
                    this.o = yj2Var4.c(new z10(a3));
                }
                this.n.e(this.T);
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
            t50 t50Var = this.t;
            w50 w50Var = t50Var.e;
            w50Var.e();
            if (w50Var.u == -9223372036854775807L) {
                w50Var.h.a(0);
            }
            w50Var.w = w50Var.a();
            if (!t50Var.j || t50Var.c()) {
                t50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            t50 t50Var = this.t;
            w50 w50Var = t50Var.e;
            if (w50Var.u != -9223372036854775807L) {
                w50Var.b.getClass();
                w50Var.u = gmc.T(SystemClock.elapsedRealtime());
            }
            w50Var.j = gmc.Z(w50Var.e, w50Var.a());
            w50Var.h.a(0);
            if (!t50Var.j || t50Var.c()) {
                t50Var.a.play();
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
        t50 t50Var = this.t;
        if (t50Var.j) {
            return;
        }
        t50Var.j = true;
        w50 w50Var = t50Var.e;
        long b = t50Var.b();
        w50Var.w = w50Var.a();
        w50Var.b.getClass();
        w50Var.u = gmc.T(SystemClock.elapsedRealtime());
        w50Var.x = b;
        t50Var.a.stop();
        t50Var.o = 0;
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
                    r30 r30Var = this.q;
                    if (r30Var.c()) {
                        ByteBuffer byteBuffer3 = r30Var.c[r30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            r30Var.d(w30.a);
                            byteBuffer = r30Var.c[r30Var.a()];
                        }
                    } else {
                        byteBuffer = w30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        r30 r30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (r30Var2.c() && !r30Var2.d) {
                            r30Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        yj2 yj2Var = this.p;
        if (yj2Var != null) {
            yj2 yj2Var2 = this.o;
            if (yj2Var2 != null) {
                this.p = yj2Var2;
                this.o = null;
                yj2Var = yj2Var2;
            }
            try {
                this.p = this.p.c(((v50) this.r).c(i((fs4) yj2Var.d)));
            } catch (u10 e) {
                gja.l(new b50(e, (fs4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        uu5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((w30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        r30 r30Var = this.q;
        if (r30Var != null) {
            fi9 fi9Var = r30Var.a;
            for (int i = 0; i < fi9Var.d; i++) {
                w30 w30Var = (w30) fi9Var.get(i);
                w30Var.c(u30.d);
                w30Var.reset();
            }
            r30Var.b.clear();
            r30Var.c = new ByteBuffer[0];
            s30 s30Var = s30.e;
            r30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            t50 t50Var = this.t;
            fo8 fo8Var = this.x;
            AudioTrack audioTrack = t50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(gmc.h(fo8Var.a, 0.1f, 8.0f)).setPitch(gmc.h(fo8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                zpd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            w50 w50Var = t50Var.e;
            w50Var.i = audioTrack.getPlaybackParams().getSpeed();
            w50Var.h.a(0);
            w50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new fo8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(a20 a20Var) {
        if (a20Var.equals(this.r)) {
            return;
        }
        ((v50) this.r).d();
        this.r = a20Var;
        bd3 bd3Var = this.s;
        if (bd3Var != null) {
            v50 v50Var = (v50) a20Var;
            v50Var.f();
            se6 se6Var = v50Var.e;
            if (se6Var == null) {
                se6Var = new se6(Thread.currentThread());
                v50Var.e = se6Var;
            }
            se6Var.a(bd3Var);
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
