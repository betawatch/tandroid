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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rb3 implements x40 {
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
    public vb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final oz6 b;
    public boolean b0;
    public final kj1 c;
    public long c0;
    public final f9c d;
    public long d0;
    public final dwb e;
    public Handler e0;
    public final dwb f;
    public final bc9 g;
    public final ArrayDeque h;
    public byte i;
    public pb3 j;
    public final tz0 k;
    public final tz0 l;
    public ti8 m;
    public u40 n;
    public vi2 o;
    public vi2 p;
    public k30 q;
    public s10 r;
    public ob3 s;
    public k50 t;
    public o00 u;
    public qb3 v;
    public qb3 w;
    public zh8 x;
    public boolean y;
    public long z;

    public rb3(c40 c40Var) {
        int deviceId;
        Context context = (Context) c40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = o00.i;
        this.b = (oz6) c40Var.d;
        this.i = (byte) 0;
        this.r = (m50) c40Var.f;
        kj1 kj1Var = new kj1();
        this.c = kj1Var;
        f9c f9cVar = new f9c();
        f9cVar.m = ifc.b;
        this.d = f9cVar;
        this.e = new dwb((byte) 1);
        this.f = new dwb((byte) 0);
        this.g = kq5.v(f9cVar, kj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new vb0();
        zh8 zh8Var = zh8.d;
        this.w = new qb3(zh8Var, 0L, 0L);
        this.x = zh8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new tz0(this);
        this.l = new tz0(this);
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
            return (int) ((lye.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = ifc.a;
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
                                        vr8.c();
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
                            vr8.c();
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
                                    String str2 = ifc.a;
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
                            return um7.e(new ze1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            okb.g(mk9.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ef3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(vb0 vb0Var) {
        if (this.V.equals(vb0Var)) {
            return;
        }
        vb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = vb0Var;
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
        kze.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) ifc.b0(ifc.T(20L), ((r10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    vi2 vi2Var = this.p;
                    int i4 = ((r10) vi2Var.e).a;
                    int i5 = vi2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = ifc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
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
                                            h = ifc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                okb.c();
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
                                            okb.c();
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

    public final void C(zh8 zh8Var) {
        if (E()) {
            this.x = zh8Var;
            x();
            return;
        }
        zh8 zh8Var2 = new zh8(ifc.h(zh8Var.a, 0.1f, 8.0f), ifc.h(zh8Var.b, 0.1f, 8.0f));
        this.x = zh8Var2;
        qb3 qb3Var = new qb3(zh8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = qb3Var;
        } else {
            this.w = qb3Var;
        }
    }

    public final void D(long j) {
        long j2;
        vi2 vi2Var = this.p;
        this.q = (k30) vi2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((cvb) vi2Var.g) != cvb.a && vi2Var.h != null) {
                zub zubVar = new zub();
                vi2 vi2Var2 = this.p;
                ((cvb) vi2Var2.g).g(vi2Var2.h, zubVar);
                j2 += zubVar.e;
            }
        }
        k30 k30Var = this.q;
        m30 m30Var = new m30();
        vi2 vi2Var3 = this.p;
        m30Var.b = (cvb) vi2Var3.g;
        m30Var.c = vi2Var3.h;
        m30Var.a = j2;
        n30 a = m30Var.a();
        bc9 bc9Var = k30Var.a;
        ArrayList arrayList = k30Var.b;
        arrayList.clear();
        k30Var.d = false;
        for (int i = 0; i < bc9Var.d; i++) {
            p30 p30Var = (p30) bc9Var.get(i);
            p30Var.c(a);
            if (p30Var.isActive()) {
                m30 m30Var2 = new m30();
                long j3 = a.a;
                m30Var2.a = j3;
                m30Var2.b = a.b;
                m30Var2.c = a.c;
                m30Var2.a = p30Var.g(j3);
                a = m30Var2.a();
                arrayList.add(p30Var);
            }
        }
        k30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= k30Var.a(); i2++) {
            k30Var.c[i2] = ((p30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        vi2 vi2Var = this.p;
        return vi2Var != null && ((r10) vi2Var.e).j;
    }

    public final void a(long j) {
        zh8 zh8Var;
        boolean E = E();
        boolean z = false;
        oz6 oz6Var = this.b;
        if (E) {
            zh8Var = zh8.d;
        } else {
            if (this.Y || !this.p.d()) {
                zh8Var = zh8.d;
            } else {
                int i = ((np4) this.p.c).Q;
                zh8Var = this.x;
                cra craVar = (cra) oz6Var.d;
                float f = zh8Var.a;
                kze.f(f > 0.0f);
                if (craVar.b != f) {
                    craVar.b = f;
                    craVar.h = true;
                }
                float f2 = zh8Var.b;
                kze.f(f2 > 0.0f);
                if (craVar.c != f2) {
                    craVar.c = f2;
                    craVar.h = true;
                }
            }
            this.x = zh8Var;
        }
        zh8 zh8Var2 = zh8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((np4) this.p.c).Q;
            z = this.y;
            ((zna) oz6Var.c).j = z;
        }
        this.y = z;
        this.h.add(new qb3(zh8Var2, Math.max(0L, j), ifc.Z(((r10) this.p.e).b, l())));
        D(j);
        u40 u40Var = this.n;
        if (u40Var != null) {
            u40Var.h(this.y);
        }
    }

    public final k50 b(r10 r10Var) {
        try {
            return ((m50) this.r).a(r10Var);
        } catch (p10 e) {
            t40 t40Var = new t40(r10Var.b, r10Var.c, r10Var.a, r10Var.f, (np4) this.p.c, r10Var.e, e);
            u40 u40Var = this.n;
            if (u40Var == null) {
                throw t40Var;
            }
            u40Var.g0(t40Var);
            throw t40Var;
        }
    }

    public final void c(r40 r40Var) {
        int i;
        k30 k30Var;
        np4 np4Var;
        int i2;
        if (this.s == null && this.a != null) {
            ob3 ob3Var = new ob3(this);
            this.s = ob3Var;
            m50 m50Var = (m50) this.r;
            m50Var.f();
            ca6 ca6Var = m50Var.e;
            if (ca6Var == null) {
                ca6Var = new ca6(Thread.currentThread());
                m50Var.e = ca6Var;
            }
            ca6Var.a(ob3Var);
        }
        np4 np4Var2 = r40Var.a;
        String str = np4Var2.t;
        int i3 = np4Var2.N;
        int i4 = np4Var2.Q;
        if ("audio/raw".equals(str)) {
            kze.f(ifc.N(i4));
            int u = ifc.u(i4) * i3;
            hq5 hq5Var = new hq5(4);
            hq5Var.d(this.g);
            hq5Var.c(this.e);
            p30[] p30VarArr = (p30[]) this.b.b;
            int length = p30VarArr.length;
            bye.a(length, p30VarArr);
            hq5Var.e(length);
            System.arraycopy(p30VarArr, 0, hq5Var.a, hq5Var.b, length);
            hq5Var.b += length;
            k30 k30Var2 = new k30(hq5Var.f());
            if (k30Var2.equals(this.q)) {
                k30Var2 = this.q;
            }
            int i5 = np4Var2.R;
            int i6 = np4Var2.S;
            f9c f9cVar = this.d;
            f9cVar.i = i5;
            f9cVar.j = i6;
            this.c.i = r40Var.b;
            l30 l30Var = new l30(np4Var2.P, i3, i4);
            try {
                bc9 bc9Var = k30Var2.a;
                if (l30Var.equals(l30.e)) {
                    throw new o30(l30Var);
                }
                for (int i7 = 0; i7 < bc9Var.d; i7++) {
                    p30 p30Var = (p30) bc9Var.get(i7);
                    l30 e = p30Var.e(l30Var);
                    if (p30Var.isActive()) {
                        kze.p(!e.equals(l30.e));
                        l30Var = e;
                    }
                }
                int i8 = l30Var.b;
                int i9 = l30Var.c;
                mp4 a = np4Var2.a();
                a.P = i9;
                a.O = l30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? np4Var2.O : -1;
                np4 np4Var3 = new np4(a);
                i = u;
                k30Var = k30Var2;
                i2 = ifc.u(i9) * i8;
                np4Var = np4Var3;
            } catch (o30 e2) {
                throw new s40(e2, np4Var2);
            }
        } else {
            iq5 iq5Var = kq5.b;
            i = -1;
            k30Var = new k30(bc9.e);
            np4Var = np4Var2;
            i2 = -1;
        }
        n10 i10 = i(np4Var);
        np4 np4Var4 = (np4) i10.a;
        try {
            r10 c = ((m50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new s40("Invalid output encoding (isOffload=" + z + ")", np4Var4);
            }
            if (c.c == 0) {
                throw new s40("Invalid output channel config (isOffload=" + z + ")", np4Var4);
            }
            this.a0 = false;
            cvb cvbVar = r40Var.c;
            s17 s17Var = r40Var.d;
            vi2 vi2Var = new vi2(np4Var2, np4Var, i, i2, c, k30Var, cvbVar, s17Var != null ? s17Var.a : null);
            if (p()) {
                this.o = vi2Var;
            } else {
                this.p = vi2Var;
            }
        } catch (m10 e3) {
            throw new s40(e3, np4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        u40 u40Var;
        u40 u40Var2;
        boolean z;
        tz0 tz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) tz0Var.c) != null) {
            ((m50) ((rb3) tz0Var.d).r).getClass();
            synchronized (k50.s) {
                z = k50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < tz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            tz0Var.c = null;
            tz0Var.a = -9223372036854775807L;
            tz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (u40Var2 = this.n) != null && !g && !this.b0) {
                    u40Var2.C();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            vi2 vi2Var = this.p;
            if (g) {
                if (!vi2Var.d()) {
                    kze.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (vi2Var.d() || remaining2 <= 0) {
                return;
            }
            kze.p(this.E > 0);
            long b0 = ifc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (l10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((r10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                w40 w40Var = new w40(e.a, (np4) this.p.c, r2);
                u40Var = this.n;
                if (u40Var != null) {
                    u40Var.g0(w40Var);
                }
                if (!z2) {
                    throw w40Var;
                }
                tz0Var.b(w40Var);
                return;
            }
            r2 = false;
            w40 w40Var2 = new w40(e.a, (np4) this.p.c, r2);
            u40Var = this.n;
            if (u40Var != null) {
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
        k30 k30Var = this.q;
        if (k30Var.c() && !k30Var.d) {
            k30Var.d = true;
            ((p30) k30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        f50 f50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new qb3(this.x, 0L, 0L);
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
            vi2 vi2Var = this.o;
            if (vi2Var != null) {
                this.p = vi2Var;
                this.o = null;
            }
            k50 k50Var = this.t;
            if (k50Var.e.d.getPlayState() == 3) {
                k50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && k50Var.c()) {
                j50 j50Var = k50Var.h;
                j50Var.getClass();
                j50Var.a();
            }
            if (i >= 24 && (f50Var = k50Var.d) != null) {
                f50Var.b();
                k50Var.d = null;
            }
            AudioTrack audioTrack = k50Var.a;
            ca6 ca6Var = k50Var.i;
            Handler q = ifc.q(null);
            synchronized (k50.s) {
                ScheduledExecutorService scheduledExecutorService = k50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new y30((byte) 9));
                    k50.t = scheduledExecutorService;
                }
                k50.u++;
                scheduledExecutorService.schedule(new bu6((Object) audioTrack, (Object) q, (Object) ca6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        tz0 tz0Var = this.l;
        tz0Var.c = null;
        tz0Var.a = -9223372036854775807L;
        tz0Var.b = -9223372036854775807L;
        tz0 tz0Var2 = this.k;
        tz0Var2.c = null;
        tz0Var2.a = -9223372036854775807L;
        tz0Var2.b = -9223372036854775807L;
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
            return ifc.Z(((r10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = zne.b(((r10) this.p.e).a);
        kze.p(b != -2147483647);
        return ifc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), ifc.Z(((r10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((qb3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (qb3) arrayDeque.remove();
        }
        qb3 qb3Var = this.w;
        long j2 = min - qb3Var.c;
        long D = ifc.D(j2, qb3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        oz6 oz6Var = this.b;
        if (isEmpty) {
            cra craVar = (cra) oz6Var.d;
            if (craVar.isActive()) {
                if (craVar.m >= 1024) {
                    long j3 = craVar.l;
                    craVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = craVar.g.a;
                    int i2 = craVar.f.a;
                    long j4 = craVar.m;
                    j2 = i == i2 ? ifc.b0(j2, o, j4, RoundingMode.DOWN) : ifc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (craVar.b * j2);
                }
            }
            qb3 qb3Var2 = this.w;
            j = qb3Var2.b + j2;
            qb3Var2.d = j2 - D;
        } else {
            qb3 qb3Var3 = this.w;
            j = qb3Var3.b + D + qb3Var3.d;
        }
        long j5 = ((zna) oz6Var.c).l;
        long Z = ifc.Z(((r10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = ifc.Z(((r10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new rd2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final n10 i(np4 np4Var) {
        n10 n10Var = new n10();
        n10Var.a = np4Var;
        n10Var.b = o00.i;
        n10Var.e = 0;
        n10Var.f = -1;
        n10Var.b = this.u;
        n10Var.d = this.i != 0;
        n10Var.c = this.W;
        n10Var.e = this.T;
        n10Var.g = this.Y;
        n10Var.f = this.X;
        n10 n10Var2 = new n10();
        n10Var2.a = (np4) n10Var.a;
        n10Var2.b = (o00) n10Var.b;
        n10Var2.c = (AudioDeviceInfo) n10Var.c;
        n10Var2.d = n10Var.d;
        n10Var2.e = n10Var.e;
        n10Var2.f = n10Var.f;
        n10Var2.g = n10Var.g;
        return n10Var2;
    }

    public final int j(np4 np4Var) {
        boolean z;
        if (!ifc.N(np4Var.Q) || np4Var.Q == 2) {
            z = false;
        } else {
            mp4 a = np4Var.a();
            a.P = 2;
            np4Var = new np4(a);
            z = true;
        }
        byte b = ((m50) this.r).b(i(np4Var)).d;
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
        kze.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    r10 r10Var = (r10) this.p.e;
                    i((np4) this.o.d);
                    if (!((r10) this.o.e).equals(r10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                k50 k50Var = this.t;
                if (k50Var != null && k50Var.c() && ((r10) this.p.e).k) {
                    this.t.e();
                    k50 k50Var2 = this.t;
                    np4 np4Var = (np4) this.p.c;
                    k50Var2.d(np4Var.R, np4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        tz0 tz0Var = this.k;
        if (!p) {
            try {
            } catch (t40 e) {
                if (e.a) {
                    throw e;
                }
                tz0Var.b(e);
                return false;
            }
        }
        tz0Var.c = null;
        tz0Var.a = -9223372036854775807L;
        tz0Var.b = -9223372036854775807L;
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
            kze.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((r10) this.p.e).a, byteBuffer);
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
                vi2 vi2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = ifc.Z(((np4) vi2Var.c).P, (vi2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    u40 u40Var = this.n;
                    if (u40Var != null) {
                        StringBuilder o = um8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        u40Var.g0(new v40(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        u40 u40Var2 = this.n;
                        if (u40Var2 != null && j4 != 0) {
                            u40Var2.j0();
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
        k50 k50Var3 = this.t;
        n50 n50Var = k50Var3.e;
        long b = k50Var3.b();
        if (n50Var.v != j2 && b > 0) {
            n50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - n50Var.v >= 200) {
                rid.f("DefaultAudioSink", "Resetting stalled audio output");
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
        k50 k50Var = this.t;
        k50Var.getClass();
        return l > ifc.b0(a, (long) k50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        k50 k50Var;
        boolean z;
        tz0 tz0Var = this.k;
        if (((Exception) tz0Var.c) != null) {
            ((m50) ((rb3) tz0Var.d).r).getClass();
            synchronized (k50.s) {
                z = k50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < tz0Var.b) {
                return false;
            }
        }
        try {
            k50Var = b((r10) this.p.e);
        } catch (t40 e) {
            r10 r10Var = (r10) this.p.e;
            int i = r10Var.f;
            boolean N = ifc.N(r10Var.a);
            vi2 vi2Var = this.p;
            if (N) {
                b = ((r10) vi2Var.e).b * vi2Var.b;
            } else {
                int i2 = ((np4) vi2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = zne.b(((r10) vi2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            r10 r10Var2 = (r10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(r10Var2.b, r10Var2.c, r10Var2.a));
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
                q10 a = ((r10) this.p.e).a();
                a.f = i;
                r10 r10Var3 = new r10(a);
                try {
                    k50 b2 = b(r10Var3);
                    this.p = this.p.c(r10Var3);
                    k50Var = b2;
                } catch (t40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((r10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = k50Var;
        pb3 pb3Var = new pb3(this, (r10) this.p.e);
        this.j = pb3Var;
        k50Var.i.a(pb3Var);
        if (this.t.c()) {
            vi2 vi2Var2 = this.p;
            if (((r10) vi2Var2.e).k) {
                k50 k50Var2 = this.t;
                np4 np4Var = (np4) vi2Var2.c;
                k50Var2.d(np4Var.R, np4Var.S);
            }
        }
        ti8 ti8Var = this.m;
        if (ti8Var != null) {
            this.t.f(ti8Var);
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
        u40 u40Var = this.n;
        if (u40Var != null) {
            Object obj = this.p.e;
            u40Var.L(new jh5((byte) 14));
            if (z2) {
                this.U = true;
                vi2 vi2Var3 = this.p;
                q10 a2 = ((r10) vi2Var3.e).a();
                a2.h = this.T;
                this.p = vi2Var3.c(new r10(a2));
                vi2 vi2Var4 = this.o;
                if (vi2Var4 != null) {
                    q10 a3 = ((r10) vi2Var4.e).a();
                    a3.h = this.T;
                    this.o = vi2Var4.c(new r10(a3));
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
            k50 k50Var = this.t;
            n50 n50Var = k50Var.e;
            n50Var.e();
            if (n50Var.u == -9223372036854775807L) {
                n50Var.h.a(0);
            }
            n50Var.w = n50Var.a();
            if (!k50Var.j || k50Var.c()) {
                k50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            k50 k50Var = this.t;
            n50 n50Var = k50Var.e;
            if (n50Var.u != -9223372036854775807L) {
                n50Var.b.getClass();
                n50Var.u = ifc.T(SystemClock.elapsedRealtime());
            }
            n50Var.j = ifc.Z(n50Var.e, n50Var.a());
            n50Var.h.a(0);
            if (!k50Var.j || k50Var.c()) {
                k50Var.a.play();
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
        k50 k50Var = this.t;
        if (k50Var.j) {
            return;
        }
        k50Var.j = true;
        n50 n50Var = k50Var.e;
        long b = k50Var.b();
        n50Var.w = n50Var.a();
        n50Var.b.getClass();
        n50Var.u = ifc.T(SystemClock.elapsedRealtime());
        n50Var.x = b;
        k50Var.a.stop();
        k50Var.o = 0;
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
                    k30 k30Var = this.q;
                    if (k30Var.c()) {
                        ByteBuffer byteBuffer3 = k30Var.c[k30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            k30Var.d(p30.a);
                            byteBuffer = k30Var.c[k30Var.a()];
                        }
                    } else {
                        byteBuffer = p30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        k30 k30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (k30Var2.c() && !k30Var2.d) {
                            k30Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        vi2 vi2Var = this.p;
        if (vi2Var != null) {
            vi2 vi2Var2 = this.o;
            if (vi2Var2 != null) {
                this.p = vi2Var2;
                this.o = null;
                vi2Var = vi2Var2;
            }
            try {
                this.p = this.p.c(((m50) this.r).c(i((np4) vi2Var.d)));
            } catch (m10 e) {
                ou9.i(new s40(e, (np4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        iq5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k30 k30Var = this.q;
        if (k30Var != null) {
            bc9 bc9Var = k30Var.a;
            for (int i = 0; i < bc9Var.d; i++) {
                p30 p30Var = (p30) bc9Var.get(i);
                p30Var.c(n30.d);
                p30Var.reset();
            }
            k30Var.b.clear();
            k30Var.c = new ByteBuffer[0];
            l30 l30Var = l30.e;
            k30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            k50 k50Var = this.t;
            zh8 zh8Var = this.x;
            AudioTrack audioTrack = k50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ifc.h(zh8Var.a, 0.1f, 8.0f)).setPitch(ifc.h(zh8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                rid.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n50 n50Var = k50Var.e;
            n50Var.i = audioTrack.getPlaybackParams().getSpeed();
            n50Var.h.a(0);
            n50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new zh8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s10 s10Var) {
        if (s10Var.equals(this.r)) {
            return;
        }
        ((m50) this.r).d();
        this.r = s10Var;
        ob3 ob3Var = this.s;
        if (ob3Var != null) {
            m50 m50Var = (m50) s10Var;
            m50Var.f();
            ca6 ca6Var = m50Var.e;
            if (ca6Var == null) {
                ca6Var = new ca6(Thread.currentThread());
                m50Var.e = ca6Var;
            }
            ca6Var.a(ob3Var);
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
