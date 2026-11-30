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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sa3 implements x30 {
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
    public va0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final vy6 b;
    public boolean b0;
    public final mi1 c;
    public long c0;
    public final u8c d;
    public long d0;
    public final tvb e;
    public Handler e0;
    public final tvb f;
    public final rb9 g;
    public final ArrayDeque h;
    public byte i;
    public qa3 j;
    public final uy0 k;
    public final uy0 l;
    public ki8 m;
    public u30 n;
    public wh2 o;
    public wh2 p;
    public k20 q;
    public s00 r;
    public pa3 s;
    public k40 t;
    public nz u;
    public ra3 v;
    public ra3 w;
    public qh8 x;
    public boolean y;
    public long z;

    public sa3(c30 c30Var) {
        int deviceId;
        Context context = (Context) c30Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = nz.i;
        this.b = (vy6) c30Var.d;
        this.i = (byte) 0;
        this.r = (m40) c30Var.f;
        mi1 mi1Var = new mi1();
        this.c = mi1Var;
        u8c u8cVar = new u8c();
        u8cVar.m = xec.b;
        this.d = u8cVar;
        this.e = new tvb((byte) 1);
        this.f = new tvb((byte) 0);
        this.g = op5.v(u8cVar, mi1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new va0();
        qh8 qh8Var = qh8.d;
        this.w = new ra3(qh8Var, 0L, 0L);
        this.x = qh8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new uy0(this);
        this.l = new uy0(this);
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
            return (int) ((zxe.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = xec.a;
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
                                        q09.c();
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
                            q09.c();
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
                                    String str2 = xec.a;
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
                            return zl7.e(new be1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            wtb.i(ck9.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return de3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(va0 va0Var) {
        if (this.V.equals(va0Var)) {
            return;
        }
        va0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = va0Var;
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
        yye.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) xec.b0(xec.T(20L), ((r00) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    wh2 wh2Var = this.p;
                    int i4 = ((r00) wh2Var.e).a;
                    int i5 = wh2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = xec.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = xec.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                wtb.g();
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
                                            wtb.g();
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

    public final void C(qh8 qh8Var) {
        if (E()) {
            this.x = qh8Var;
            x();
            return;
        }
        qh8 qh8Var2 = new qh8(xec.h(qh8Var.a, 0.1f, 8.0f), xec.h(qh8Var.b, 0.1f, 8.0f));
        this.x = qh8Var2;
        ra3 ra3Var = new ra3(qh8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ra3Var;
        } else {
            this.w = ra3Var;
        }
    }

    public final void D(long j) {
        long j2;
        wh2 wh2Var = this.p;
        this.q = (k20) wh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((qub) wh2Var.g) != qub.a && wh2Var.h != null) {
                nub nubVar = new nub();
                wh2 wh2Var2 = this.p;
                ((qub) wh2Var2.g).g(wh2Var2.h, nubVar);
                j2 += nubVar.e;
            }
        }
        k20 k20Var = this.q;
        m20 m20Var = new m20();
        wh2 wh2Var3 = this.p;
        m20Var.b = (qub) wh2Var3.g;
        m20Var.c = wh2Var3.h;
        m20Var.a = j2;
        n20 a = m20Var.a();
        rb9 rb9Var = k20Var.a;
        ArrayList arrayList = k20Var.b;
        arrayList.clear();
        k20Var.d = false;
        for (int i = 0; i < rb9Var.d; i++) {
            p20 p20Var = (p20) rb9Var.get(i);
            p20Var.c(a);
            if (p20Var.isActive()) {
                m20 m20Var2 = new m20();
                long j3 = a.a;
                m20Var2.a = j3;
                m20Var2.b = a.b;
                m20Var2.c = a.c;
                m20Var2.a = p20Var.g(j3);
                a = m20Var2.a();
                arrayList.add(p20Var);
            }
        }
        k20Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= k20Var.a(); i2++) {
            k20Var.c[i2] = ((p20) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        wh2 wh2Var = this.p;
        return wh2Var != null && ((r00) wh2Var.e).j;
    }

    public final void a(long j) {
        qh8 qh8Var;
        boolean E = E();
        boolean z = false;
        vy6 vy6Var = this.b;
        if (E) {
            qh8Var = qh8.d;
        } else {
            if (this.Y || !this.p.d()) {
                qh8Var = qh8.d;
            } else {
                int i = ((ip4) this.p.c).Q;
                qh8Var = this.x;
                tqa tqaVar = (tqa) vy6Var.d;
                float f = qh8Var.a;
                yye.f(f > 0.0f);
                if (tqaVar.b != f) {
                    tqaVar.b = f;
                    tqaVar.h = true;
                }
                float f2 = qh8Var.b;
                yye.f(f2 > 0.0f);
                if (tqaVar.c != f2) {
                    tqaVar.c = f2;
                    tqaVar.h = true;
                }
            }
            this.x = qh8Var;
        }
        qh8 qh8Var2 = qh8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ip4) this.p.c).Q;
            z = this.y;
            ((qna) vy6Var.c).j = z;
        }
        this.y = z;
        this.h.add(new ra3(qh8Var2, Math.max(0L, j), xec.Z(((r00) this.p.e).b, l())));
        D(j);
        u30 u30Var = this.n;
        if (u30Var != null) {
            u30Var.h(this.y);
        }
    }

    public final k40 b(r00 r00Var) {
        try {
            return ((m40) this.r).a(r00Var);
        } catch (p00 e) {
            t30 t30Var = new t30(r00Var.b, r00Var.c, r00Var.a, r00Var.f, (ip4) this.p.c, r00Var.e, e);
            u30 u30Var = this.n;
            if (u30Var == null) {
                throw t30Var;
            }
            u30Var.h0(t30Var);
            throw t30Var;
        }
    }

    public final void c(r30 r30Var) {
        int i;
        k20 k20Var;
        ip4 ip4Var;
        int i2;
        if (this.s == null && this.a != null) {
            pa3 pa3Var = new pa3(this);
            this.s = pa3Var;
            m40 m40Var = (m40) this.r;
            m40Var.f();
            h96 h96Var = m40Var.e;
            if (h96Var == null) {
                h96Var = new h96(Thread.currentThread());
                m40Var.e = h96Var;
            }
            h96Var.a(pa3Var);
        }
        ip4 ip4Var2 = r30Var.a;
        String str = ip4Var2.t;
        int i3 = ip4Var2.N;
        int i4 = ip4Var2.Q;
        if ("audio/raw".equals(str)) {
            yye.f(xec.N(i4));
            int u = xec.u(i4) * i3;
            lp5 lp5Var = new lp5(4);
            lp5Var.d(this.g);
            lp5Var.c(this.e);
            p20[] p20VarArr = (p20[]) this.b.b;
            int length = p20VarArr.length;
            pxe.a(length, p20VarArr);
            lp5Var.e(length);
            System.arraycopy(p20VarArr, 0, lp5Var.a, lp5Var.b, length);
            lp5Var.b += length;
            k20 k20Var2 = new k20(lp5Var.f());
            if (k20Var2.equals(this.q)) {
                k20Var2 = this.q;
            }
            int i5 = ip4Var2.R;
            int i6 = ip4Var2.S;
            u8c u8cVar = this.d;
            u8cVar.i = i5;
            u8cVar.j = i6;
            this.c.i = r30Var.b;
            l20 l20Var = new l20(ip4Var2.P, i3, i4);
            try {
                rb9 rb9Var = k20Var2.a;
                if (l20Var.equals(l20.e)) {
                    throw new o20(l20Var);
                }
                for (int i7 = 0; i7 < rb9Var.d; i7++) {
                    p20 p20Var = (p20) rb9Var.get(i7);
                    l20 e = p20Var.e(l20Var);
                    if (p20Var.isActive()) {
                        yye.p(!e.equals(l20.e));
                        l20Var = e;
                    }
                }
                int i8 = l20Var.b;
                int i9 = l20Var.c;
                hp4 a = ip4Var2.a();
                a.P = i9;
                a.O = l20Var.a;
                a.M = i8;
                a.N = i8 == i3 ? ip4Var2.O : -1;
                ip4 ip4Var3 = new ip4(a);
                i = u;
                k20Var = k20Var2;
                i2 = xec.u(i9) * i8;
                ip4Var = ip4Var3;
            } catch (o20 e2) {
                throw new s30(e2, ip4Var2);
            }
        } else {
            mp5 mp5Var = op5.b;
            i = -1;
            k20Var = new k20(rb9.e);
            ip4Var = ip4Var2;
            i2 = -1;
        }
        n00 i10 = i(ip4Var);
        ip4 ip4Var4 = (ip4) i10.a;
        try {
            r00 c = ((m40) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new s30("Invalid output encoding (isOffload=" + z + ")", ip4Var4);
            }
            if (c.c == 0) {
                throw new s30("Invalid output channel config (isOffload=" + z + ")", ip4Var4);
            }
            this.a0 = false;
            qub qubVar = r30Var.c;
            z07 z07Var = r30Var.d;
            wh2 wh2Var = new wh2(ip4Var2, ip4Var, i, i2, c, k20Var, qubVar, z07Var != null ? z07Var.a : null);
            if (p()) {
                this.o = wh2Var;
            } else {
                this.p = wh2Var;
            }
        } catch (m00 e3) {
            throw new s30(e3, ip4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        u30 u30Var;
        u30 u30Var2;
        boolean z;
        uy0 uy0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) uy0Var.c) != null) {
            ((m40) ((sa3) uy0Var.d).r).getClass();
            synchronized (k40.s) {
                z = k40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < uy0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            uy0Var.c = null;
            uy0Var.a = -9223372036854775807L;
            uy0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (u30Var2 = this.n) != null && !g && !this.b0) {
                    u30Var2.D();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            wh2 wh2Var = this.p;
            if (g) {
                if (!wh2Var.d()) {
                    yye.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (wh2Var.d() || remaining2 <= 0) {
                return;
            }
            yye.p(this.E > 0);
            long b0 = xec.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (l00 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((r00) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                w30 w30Var = new w30(e.a, (ip4) this.p.c, r2);
                u30Var = this.n;
                if (u30Var != null) {
                    u30Var.h0(w30Var);
                }
                if (!z2) {
                    throw w30Var;
                }
                uy0Var.b(w30Var);
                return;
            }
            r2 = false;
            w30 w30Var2 = new w30(e.a, (ip4) this.p.c, r2);
            u30Var = this.n;
            if (u30Var != null) {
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
        k20 k20Var = this.q;
        if (k20Var.c() && !k20Var.d) {
            k20Var.d = true;
            ((p20) k20Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        f40 f40Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ra3(this.x, 0L, 0L);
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
            wh2 wh2Var = this.o;
            if (wh2Var != null) {
                this.p = wh2Var;
                this.o = null;
            }
            k40 k40Var = this.t;
            if (k40Var.e.d.getPlayState() == 3) {
                k40Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && k40Var.c()) {
                j40 j40Var = k40Var.h;
                j40Var.getClass();
                j40Var.a();
            }
            if (i >= 24 && (f40Var = k40Var.d) != null) {
                f40Var.b();
                k40Var.d = null;
            }
            AudioTrack audioTrack = k40Var.a;
            h96 h96Var = k40Var.i;
            Handler q = xec.q(null);
            synchronized (k40.s) {
                ScheduledExecutorService scheduledExecutorService = k40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new x20((byte) 9));
                    k40.t = scheduledExecutorService;
                }
                k40.u++;
                scheduledExecutorService.schedule(new ht6((Object) audioTrack, (Object) q, (Object) h96Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        uy0 uy0Var = this.l;
        uy0Var.c = null;
        uy0Var.a = -9223372036854775807L;
        uy0Var.b = -9223372036854775807L;
        uy0 uy0Var2 = this.k;
        uy0Var2.c = null;
        uy0Var2.a = -9223372036854775807L;
        uy0Var2.b = -9223372036854775807L;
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
            return xec.Z(((r00) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = mne.b(((r00) this.p.e).a);
        yye.p(b != -2147483647);
        return xec.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), xec.Z(((r00) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((ra3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (ra3) arrayDeque.remove();
        }
        ra3 ra3Var = this.w;
        long j2 = min - ra3Var.c;
        long D = xec.D(j2, ra3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        vy6 vy6Var = this.b;
        if (isEmpty) {
            tqa tqaVar = (tqa) vy6Var.d;
            if (tqaVar.isActive()) {
                if (tqaVar.m >= 1024) {
                    long j3 = tqaVar.l;
                    tqaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = tqaVar.g.a;
                    int i2 = tqaVar.f.a;
                    long j4 = tqaVar.m;
                    j2 = i == i2 ? xec.b0(j2, o, j4, RoundingMode.DOWN) : xec.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (tqaVar.b * j2);
                }
            }
            ra3 ra3Var2 = this.w;
            j = ra3Var2.b + j2;
            ra3Var2.d = j2 - D;
        } else {
            ra3 ra3Var3 = this.w;
            j = ra3Var3.b + D + ra3Var3.d;
        }
        long j5 = ((qna) vy6Var.c).l;
        long Z = xec.Z(((r00) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = xec.Z(((r00) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new ee2(this, (byte) 25), 100L);
        }
        return Z;
    }

    public final n00 i(ip4 ip4Var) {
        n00 n00Var = new n00();
        n00Var.a = ip4Var;
        n00Var.b = nz.i;
        n00Var.e = 0;
        n00Var.f = -1;
        n00Var.b = this.u;
        n00Var.d = this.i != 0;
        n00Var.c = this.W;
        n00Var.e = this.T;
        n00Var.g = this.Y;
        n00Var.f = this.X;
        n00 n00Var2 = new n00();
        n00Var2.a = (ip4) n00Var.a;
        n00Var2.b = (nz) n00Var.b;
        n00Var2.c = (AudioDeviceInfo) n00Var.c;
        n00Var2.d = n00Var.d;
        n00Var2.e = n00Var.e;
        n00Var2.f = n00Var.f;
        n00Var2.g = n00Var.g;
        return n00Var2;
    }

    public final int j(ip4 ip4Var) {
        boolean z;
        if (!xec.N(ip4Var.Q) || ip4Var.Q == 2) {
            z = false;
        } else {
            hp4 a = ip4Var.a();
            a.P = 2;
            ip4Var = new ip4(a);
            z = true;
        }
        byte b = ((m40) this.r).b(i(ip4Var)).d;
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
        yye.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    r00 r00Var = (r00) this.p.e;
                    i((ip4) this.o.d);
                    if (!((r00) this.o.e).equals(r00Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                k40 k40Var = this.t;
                if (k40Var != null && k40Var.c() && ((r00) this.p.e).k) {
                    this.t.e();
                    k40 k40Var2 = this.t;
                    ip4 ip4Var = (ip4) this.p.c;
                    k40Var2.d(ip4Var.R, ip4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        uy0 uy0Var = this.k;
        if (!p) {
            try {
            } catch (t30 e) {
                if (e.a) {
                    throw e;
                }
                uy0Var.b(e);
                return false;
            }
        }
        uy0Var.c = null;
        uy0Var.a = -9223372036854775807L;
        uy0Var.b = -9223372036854775807L;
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
            yye.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((r00) this.p.e).a, byteBuffer);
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
                wh2 wh2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = xec.Z(((ip4) wh2Var.c).P, (wh2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    u30 u30Var = this.n;
                    if (u30Var != null) {
                        StringBuilder o = km8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        u30Var.h0(new v30(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        u30 u30Var2 = this.n;
                        if (u30Var2 != null && j4 != 0) {
                            u30Var2.l0();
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
        k40 k40Var3 = this.t;
        n40 n40Var = k40Var3.e;
        long b = k40Var3.b();
        if (n40Var.v != j2 && b > 0) {
            n40Var.b.getClass();
            if (SystemClock.elapsedRealtime() - n40Var.v >= 200) {
                bid.f("DefaultAudioSink", "Resetting stalled audio output");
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
        k40 k40Var = this.t;
        k40Var.getClass();
        return l > xec.b0(a, (long) k40Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        k40 k40Var;
        boolean z;
        uy0 uy0Var = this.k;
        if (((Exception) uy0Var.c) != null) {
            ((m40) ((sa3) uy0Var.d).r).getClass();
            synchronized (k40.s) {
                z = k40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < uy0Var.b) {
                return false;
            }
        }
        try {
            k40Var = b((r00) this.p.e);
        } catch (t30 e) {
            r00 r00Var = (r00) this.p.e;
            int i = r00Var.f;
            boolean N = xec.N(r00Var.a);
            wh2 wh2Var = this.p;
            if (N) {
                b = ((r00) wh2Var.e).b * wh2Var.b;
            } else {
                int i2 = ((ip4) wh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = mne.b(((r00) wh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            r00 r00Var2 = (r00) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(r00Var2.b, r00Var2.c, r00Var2.a));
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
                q00 a = ((r00) this.p.e).a();
                a.f = i;
                r00 r00Var3 = new r00(a);
                try {
                    k40 b2 = b(r00Var3);
                    this.p = this.p.c(r00Var3);
                    k40Var = b2;
                } catch (t30 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((r00) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = k40Var;
        qa3 qa3Var = new qa3(this, (r00) this.p.e);
        this.j = qa3Var;
        k40Var.i.a(qa3Var);
        if (this.t.c()) {
            wh2 wh2Var2 = this.p;
            if (((r00) wh2Var2.e).k) {
                k40 k40Var2 = this.t;
                ip4 ip4Var = (ip4) wh2Var2.c;
                k40Var2.d(ip4Var.R, ip4Var.S);
            }
        }
        ki8 ki8Var = this.m;
        if (ki8Var != null) {
            this.t.f(ki8Var);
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
        u30 u30Var = this.n;
        if (u30Var != null) {
            Object obj = this.p.e;
            u30Var.M(new og5((byte) 14));
            if (z2) {
                this.U = true;
                wh2 wh2Var3 = this.p;
                q00 a2 = ((r00) wh2Var3.e).a();
                a2.h = this.T;
                this.p = wh2Var3.c(new r00(a2));
                wh2 wh2Var4 = this.o;
                if (wh2Var4 != null) {
                    q00 a3 = ((r00) wh2Var4.e).a();
                    a3.h = this.T;
                    this.o = wh2Var4.c(new r00(a3));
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
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            n40Var.e();
            if (n40Var.u == -9223372036854775807L) {
                n40Var.h.a(0);
            }
            n40Var.w = n40Var.a();
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            if (n40Var.u != -9223372036854775807L) {
                n40Var.b.getClass();
                n40Var.u = xec.T(SystemClock.elapsedRealtime());
            }
            n40Var.j = xec.Z(n40Var.e, n40Var.a());
            n40Var.h.a(0);
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.play();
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
        k40 k40Var = this.t;
        if (k40Var.j) {
            return;
        }
        k40Var.j = true;
        n40 n40Var = k40Var.e;
        long b = k40Var.b();
        n40Var.w = n40Var.a();
        n40Var.b.getClass();
        n40Var.u = xec.T(SystemClock.elapsedRealtime());
        n40Var.x = b;
        k40Var.a.stop();
        k40Var.o = 0;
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
                    k20 k20Var = this.q;
                    if (k20Var.c()) {
                        ByteBuffer byteBuffer3 = k20Var.c[k20Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            k20Var.d(p20.a);
                            byteBuffer = k20Var.c[k20Var.a()];
                        }
                    } else {
                        byteBuffer = p20.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        k20 k20Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (k20Var2.c() && !k20Var2.d) {
                            k20Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        wh2 wh2Var = this.p;
        if (wh2Var != null) {
            wh2 wh2Var2 = this.o;
            if (wh2Var2 != null) {
                this.p = wh2Var2;
                this.o = null;
                wh2Var = wh2Var2;
            }
            try {
                this.p = this.p.c(((m40) this.r).c(i((ip4) wh2Var.d)));
            } catch (m00 e) {
                eu9.l(new s30(e, (ip4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mp5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k20 k20Var = this.q;
        if (k20Var != null) {
            rb9 rb9Var = k20Var.a;
            for (int i = 0; i < rb9Var.d; i++) {
                p20 p20Var = (p20) rb9Var.get(i);
                p20Var.c(n20.d);
                p20Var.reset();
            }
            k20Var.b.clear();
            k20Var.c = new ByteBuffer[0];
            l20 l20Var = l20.e;
            k20Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            k40 k40Var = this.t;
            qh8 qh8Var = this.x;
            AudioTrack audioTrack = k40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(xec.h(qh8Var.a, 0.1f, 8.0f)).setPitch(xec.h(qh8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bid.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n40 n40Var = k40Var.e;
            n40Var.i = audioTrack.getPlaybackParams().getSpeed();
            n40Var.h.a(0);
            n40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new qh8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s00 s00Var) {
        if (s00Var.equals(this.r)) {
            return;
        }
        ((m40) this.r).d();
        this.r = s00Var;
        pa3 pa3Var = this.s;
        if (pa3Var != null) {
            m40 m40Var = (m40) s00Var;
            m40Var.f();
            h96 h96Var = m40Var.e;
            if (h96Var == null) {
                h96Var = new h96(Thread.currentThread());
                m40Var.e = h96Var;
            }
            h96Var.a(pa3Var);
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
