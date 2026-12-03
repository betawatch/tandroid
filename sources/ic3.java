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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ic3 implements u40 {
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
    public sb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final o17 b;
    public boolean b0;
    public final lj1 c;
    public long c0;
    public final ccc d;
    public long d0;
    public final azb e;
    public Handler e0;
    public final azb f;
    public final te9 g;
    public final ArrayDeque h;
    public byte i;
    public gc3 j;
    public final rz0 k;
    public final rz0 l;
    public ol8 m;
    public r40 n;
    public dj2 o;
    public dj2 p;
    public h30 q;
    public q10 r;
    public fc3 s;
    public h50 t;
    public n00 u;
    public hc3 v;
    public hc3 w;
    public uk8 x;
    public boolean y;
    public long z;

    public ic3(z30 z30Var) {
        int deviceId;
        Context context = (Context) z30Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = n00.i;
        this.b = (o17) z30Var.d;
        this.i = (byte) 0;
        this.r = (j50) z30Var.f;
        lj1 lj1Var = new lj1();
        this.c = lj1Var;
        ccc cccVar = new ccc();
        cccVar.m = hic.b;
        this.d = cccVar;
        this.e = new azb((byte) 1);
        this.f = new azb((byte) 0);
        this.g = js5.v(cccVar, lj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new sb0();
        uk8 uk8Var = uk8.d;
        this.w = new hc3(uk8Var, 0L, 0L);
        this.x = uk8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new rz0(this);
        this.l = new rz0(this);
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
            return (int) ((y1f.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                            return ro7.e(new ze1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            knb.g(dn9.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return uf3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(sb0 sb0Var) {
        if (this.V.equals(sb0Var)) {
            return;
        }
        sb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = sb0Var;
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
        w2f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) hic.b0(hic.T(20L), ((p10) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    dj2 dj2Var = this.p;
                    int i4 = ((p10) dj2Var.e).a;
                    int i5 = dj2Var.b;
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
        hc3 hc3Var = new hc3(uk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = hc3Var;
        } else {
            this.w = hc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        dj2 dj2Var = this.p;
        this.q = (h30) dj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((xxb) dj2Var.g) != xxb.a && dj2Var.h != null) {
                uxb uxbVar = new uxb();
                dj2 dj2Var2 = this.p;
                ((xxb) dj2Var2.g).g(dj2Var2.h, uxbVar);
                j2 += uxbVar.e;
            }
        }
        h30 h30Var = this.q;
        j30 j30Var = new j30();
        dj2 dj2Var3 = this.p;
        j30Var.b = (xxb) dj2Var3.g;
        j30Var.c = dj2Var3.h;
        j30Var.a = j2;
        k30 a = j30Var.a();
        te9 te9Var = h30Var.a;
        ArrayList arrayList = h30Var.b;
        arrayList.clear();
        h30Var.d = false;
        for (int i = 0; i < te9Var.d; i++) {
            m30 m30Var = (m30) te9Var.get(i);
            m30Var.c(a);
            if (m30Var.isActive()) {
                j30 j30Var2 = new j30();
                long j3 = a.a;
                j30Var2.a = j3;
                j30Var2.b = a.b;
                j30Var2.c = a.c;
                j30Var2.a = m30Var.g(j3);
                a = j30Var2.a();
                arrayList.add(m30Var);
            }
        }
        h30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= h30Var.a(); i2++) {
            h30Var.c[i2] = ((m30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        dj2 dj2Var = this.p;
        return dj2Var != null && ((p10) dj2Var.e).j;
    }

    public final void a(long j) {
        uk8 uk8Var;
        boolean E = E();
        boolean z = false;
        o17 o17Var = this.b;
        if (E) {
            uk8Var = uk8.d;
        } else {
            if (this.Y || !this.p.d()) {
                uk8Var = uk8.d;
            } else {
                int i = ((dr4) this.p.c).Q;
                uk8Var = this.x;
                zta ztaVar = (zta) o17Var.d;
                float f = uk8Var.a;
                w2f.f(f > 0.0f);
                if (ztaVar.b != f) {
                    ztaVar.b = f;
                    ztaVar.h = true;
                }
                float f2 = uk8Var.b;
                w2f.f(f2 > 0.0f);
                if (ztaVar.c != f2) {
                    ztaVar.c = f2;
                    ztaVar.h = true;
                }
            }
            this.x = uk8Var;
        }
        uk8 uk8Var2 = uk8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((dr4) this.p.c).Q;
            z = this.y;
            ((vqa) o17Var.c).j = z;
        }
        this.y = z;
        this.h.add(new hc3(uk8Var2, Math.max(0L, j), hic.Z(((p10) this.p.e).b, l())));
        D(j);
        r40 r40Var = this.n;
        if (r40Var != null) {
            r40Var.i(this.y);
        }
    }

    public final h50 b(p10 p10Var) {
        try {
            return ((j50) this.r).a(p10Var);
        } catch (n10 e) {
            q40 q40Var = new q40(p10Var.b, p10Var.c, p10Var.a, p10Var.f, (dr4) this.p.c, p10Var.e, e);
            r40 r40Var = this.n;
            if (r40Var == null) {
                throw q40Var;
            }
            r40Var.g0(q40Var);
            throw q40Var;
        }
    }

    public final void c(o40 o40Var) {
        int i;
        h30 h30Var;
        dr4 dr4Var;
        int i2;
        if (this.s == null && this.a != null) {
            fc3 fc3Var = new fc3(this);
            this.s = fc3Var;
            j50 j50Var = (j50) this.r;
            j50Var.f();
            cc6 cc6Var = j50Var.e;
            if (cc6Var == null) {
                cc6Var = new cc6(Thread.currentThread());
                j50Var.e = cc6Var;
            }
            cc6Var.a(fc3Var);
        }
        dr4 dr4Var2 = o40Var.a;
        String str = dr4Var2.t;
        int i3 = dr4Var2.N;
        int i4 = dr4Var2.Q;
        if ("audio/raw".equals(str)) {
            w2f.f(hic.N(i4));
            int u = hic.u(i4) * i3;
            gs5 gs5Var = new gs5(4);
            gs5Var.d(this.g);
            gs5Var.c(this.e);
            m30[] m30VarArr = (m30[]) this.b.b;
            int length = m30VarArr.length;
            m1f.a(length, m30VarArr);
            gs5Var.e(length);
            System.arraycopy(m30VarArr, 0, gs5Var.a, gs5Var.b, length);
            gs5Var.b += length;
            h30 h30Var2 = new h30(gs5Var.f());
            if (h30Var2.equals(this.q)) {
                h30Var2 = this.q;
            }
            int i5 = dr4Var2.R;
            int i6 = dr4Var2.S;
            ccc cccVar = this.d;
            cccVar.i = i5;
            cccVar.j = i6;
            this.c.i = o40Var.b;
            i30 i30Var = new i30(dr4Var2.P, i3, i4);
            try {
                te9 te9Var = h30Var2.a;
                if (i30Var.equals(i30.e)) {
                    throw new l30(i30Var);
                }
                for (int i7 = 0; i7 < te9Var.d; i7++) {
                    m30 m30Var = (m30) te9Var.get(i7);
                    i30 e = m30Var.e(i30Var);
                    if (m30Var.isActive()) {
                        w2f.p(!e.equals(i30.e));
                        i30Var = e;
                    }
                }
                int i8 = i30Var.b;
                int i9 = i30Var.c;
                cr4 a = dr4Var2.a();
                a.P = i9;
                a.O = i30Var.a;
                a.M = i8;
                a.N = i8 == i3 ? dr4Var2.O : -1;
                dr4 dr4Var3 = new dr4(a);
                i = u;
                h30Var = h30Var2;
                i2 = hic.u(i9) * i8;
                dr4Var = dr4Var3;
            } catch (l30 e2) {
                throw new p40(e2, dr4Var2);
            }
        } else {
            hs5 hs5Var = js5.b;
            i = -1;
            h30Var = new h30(te9.e);
            dr4Var = dr4Var2;
            i2 = -1;
        }
        l10 i10 = i(dr4Var);
        dr4 dr4Var4 = (dr4) i10.a;
        try {
            p10 c = ((j50) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new p40("Invalid output encoding (isOffload=" + z + ")", dr4Var4);
            }
            if (c.c == 0) {
                throw new p40("Invalid output channel config (isOffload=" + z + ")", dr4Var4);
            }
            this.a0 = false;
            xxb xxbVar = o40Var.c;
            s37 s37Var = o40Var.d;
            dj2 dj2Var = new dj2(dr4Var2, dr4Var, i, i2, c, h30Var, xxbVar, s37Var != null ? s37Var.a : null);
            if (p()) {
                this.o = dj2Var;
            } else {
                this.p = dj2Var;
            }
        } catch (k10 e3) {
            throw new p40(e3, dr4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        r40 r40Var;
        r40 r40Var2;
        boolean z;
        rz0 rz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) rz0Var.c) != null) {
            ((j50) ((ic3) rz0Var.d).r).getClass();
            synchronized (h50.s) {
                z = h50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < rz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            rz0Var.c = null;
            rz0Var.a = -9223372036854775807L;
            rz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (r40Var2 = this.n) != null && !g && !this.b0) {
                    r40Var2.A();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            dj2 dj2Var = this.p;
            if (g) {
                if (!dj2Var.d()) {
                    w2f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (dj2Var.d() || remaining2 <= 0) {
                return;
            }
            w2f.p(this.E > 0);
            long b0 = hic.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (j10 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((p10) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                t40 t40Var = new t40(e.a, (dr4) this.p.c, r2);
                r40Var = this.n;
                if (r40Var != null) {
                    r40Var.g0(t40Var);
                }
                if (!z2) {
                    throw t40Var;
                }
                rz0Var.b(t40Var);
                return;
            }
            r2 = false;
            t40 t40Var2 = new t40(e.a, (dr4) this.p.c, r2);
            r40Var = this.n;
            if (r40Var != null) {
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
        h30 h30Var = this.q;
        if (h30Var.c() && !h30Var.d) {
            h30Var.d = true;
            ((m30) h30Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        c50 c50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new hc3(this.x, 0L, 0L);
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
            dj2 dj2Var = this.o;
            if (dj2Var != null) {
                this.p = dj2Var;
                this.o = null;
            }
            h50 h50Var = this.t;
            if (h50Var.e.d.getPlayState() == 3) {
                h50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && h50Var.c()) {
                g50 g50Var = h50Var.h;
                g50Var.getClass();
                g50Var.a();
            }
            if (i >= 24 && (c50Var = h50Var.d) != null) {
                c50Var.b();
                h50Var.d = null;
            }
            AudioTrack audioTrack = h50Var.a;
            cc6 cc6Var = h50Var.i;
            Handler q = hic.q(null);
            synchronized (h50.s) {
                ScheduledExecutorService scheduledExecutorService = h50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new u30((byte) 9));
                    h50.t = scheduledExecutorService;
                }
                h50.u++;
                scheduledExecutorService.schedule(new aw6((Object) audioTrack, (Object) q, (Object) cc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        rz0 rz0Var = this.l;
        rz0Var.c = null;
        rz0Var.a = -9223372036854775807L;
        rz0Var.b = -9223372036854775807L;
        rz0 rz0Var2 = this.k;
        rz0Var2.c = null;
        rz0Var2.a = -9223372036854775807L;
        rz0Var2.b = -9223372036854775807L;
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
            return hic.Z(((p10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = qre.b(((p10) this.p.e).a);
        w2f.p(b != -2147483647);
        return hic.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), hic.Z(((p10) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((hc3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (hc3) arrayDeque.remove();
        }
        hc3 hc3Var = this.w;
        long j2 = min - hc3Var.c;
        long D = hic.D(j2, hc3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        o17 o17Var = this.b;
        if (isEmpty) {
            zta ztaVar = (zta) o17Var.d;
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
            hc3 hc3Var2 = this.w;
            j = hc3Var2.b + j2;
            hc3Var2.d = j2 - D;
        } else {
            hc3 hc3Var3 = this.w;
            j = hc3Var3.b + D + hc3Var3.d;
        }
        long j5 = ((vqa) o17Var.c).l;
        long Z = hic.Z(((p10) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = hic.Z(((p10) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new be2(this, (byte) 27), 100L);
        }
        return Z;
    }

    public final l10 i(dr4 dr4Var) {
        l10 l10Var = new l10();
        l10Var.a = dr4Var;
        l10Var.b = n00.i;
        l10Var.e = 0;
        l10Var.f = -1;
        l10Var.b = this.u;
        l10Var.d = this.i != 0;
        l10Var.c = this.W;
        l10Var.e = this.T;
        l10Var.g = this.Y;
        l10Var.f = this.X;
        l10 l10Var2 = new l10();
        l10Var2.a = (dr4) l10Var.a;
        l10Var2.b = (n00) l10Var.b;
        l10Var2.c = (AudioDeviceInfo) l10Var.c;
        l10Var2.d = l10Var.d;
        l10Var2.e = l10Var.e;
        l10Var2.f = l10Var.f;
        l10Var2.g = l10Var.g;
        return l10Var2;
    }

    public final int j(dr4 dr4Var) {
        boolean z;
        if (!hic.N(dr4Var.Q) || dr4Var.Q == 2) {
            z = false;
        } else {
            cr4 a = dr4Var.a();
            a.P = 2;
            dr4Var = new dr4(a);
            z = true;
        }
        byte b = ((j50) this.r).b(i(dr4Var)).d;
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
        w2f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    p10 p10Var = (p10) this.p.e;
                    i((dr4) this.o.d);
                    if (!((p10) this.o.e).equals(p10Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                h50 h50Var = this.t;
                if (h50Var != null && h50Var.c() && ((p10) this.p.e).k) {
                    this.t.e();
                    h50 h50Var2 = this.t;
                    dr4 dr4Var = (dr4) this.p.c;
                    h50Var2.d(dr4Var.R, dr4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        rz0 rz0Var = this.k;
        if (!p) {
            try {
            } catch (q40 e) {
                if (e.a) {
                    throw e;
                }
                rz0Var.b(e);
                return false;
            }
        }
        rz0Var.c = null;
        rz0Var.a = -9223372036854775807L;
        rz0Var.b = -9223372036854775807L;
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
            w2f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((p10) this.p.e).a, byteBuffer);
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
                dj2 dj2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = hic.Z(((dr4) dj2Var.c).P, (dj2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    r40 r40Var = this.n;
                    if (r40Var != null) {
                        StringBuilder o = op8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        r40Var.g0(new s40(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        r40 r40Var2 = this.n;
                        if (r40Var2 != null && j4 != 0) {
                            r40Var2.j0();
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
        h50 h50Var3 = this.t;
        k50 k50Var = h50Var3.e;
        long b = h50Var3.b();
        if (k50Var.v != j2 && b > 0) {
            k50Var.b.getClass();
            if (SystemClock.elapsedRealtime() - k50Var.v >= 200) {
                bmd.f("DefaultAudioSink", "Resetting stalled audio output");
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
        h50 h50Var = this.t;
        h50Var.getClass();
        return l > hic.b0(a, (long) h50Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        h50 h50Var;
        boolean z;
        rz0 rz0Var = this.k;
        if (((Exception) rz0Var.c) != null) {
            ((j50) ((ic3) rz0Var.d).r).getClass();
            synchronized (h50.s) {
                z = h50.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < rz0Var.b) {
                return false;
            }
        }
        try {
            h50Var = b((p10) this.p.e);
        } catch (q40 e) {
            p10 p10Var = (p10) this.p.e;
            int i = p10Var.f;
            boolean N = hic.N(p10Var.a);
            dj2 dj2Var = this.p;
            if (N) {
                b = ((p10) dj2Var.e).b * dj2Var.b;
            } else {
                int i2 = ((dr4) dj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = qre.b(((p10) dj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            p10 p10Var2 = (p10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(p10Var2.b, p10Var2.c, p10Var2.a));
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
                o10 a = ((p10) this.p.e).a();
                a.f = i;
                p10 p10Var3 = new p10(a);
                try {
                    h50 b2 = b(p10Var3);
                    this.p = this.p.c(p10Var3);
                    h50Var = b2;
                } catch (q40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((p10) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = h50Var;
        gc3 gc3Var = new gc3(this, (p10) this.p.e);
        this.j = gc3Var;
        h50Var.i.a(gc3Var);
        if (this.t.c()) {
            dj2 dj2Var2 = this.p;
            if (((p10) dj2Var2.e).k) {
                h50 h50Var2 = this.t;
                dr4 dr4Var = (dr4) dj2Var2.c;
                h50Var2.d(dr4Var.R, dr4Var.S);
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
        r40 r40Var = this.n;
        if (r40Var != null) {
            Object obj = this.p.e;
            r40Var.K(new kj5((byte) 14));
            if (z2) {
                this.U = true;
                dj2 dj2Var3 = this.p;
                o10 a2 = ((p10) dj2Var3.e).a();
                a2.h = this.T;
                this.p = dj2Var3.c(new p10(a2));
                dj2 dj2Var4 = this.o;
                if (dj2Var4 != null) {
                    o10 a3 = ((p10) dj2Var4.e).a();
                    a3.h = this.T;
                    this.o = dj2Var4.c(new p10(a3));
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
            h50 h50Var = this.t;
            k50 k50Var = h50Var.e;
            k50Var.e();
            if (k50Var.u == -9223372036854775807L) {
                k50Var.h.a(0);
            }
            k50Var.w = k50Var.a();
            if (!h50Var.j || h50Var.c()) {
                h50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            h50 h50Var = this.t;
            k50 k50Var = h50Var.e;
            if (k50Var.u != -9223372036854775807L) {
                k50Var.b.getClass();
                k50Var.u = hic.T(SystemClock.elapsedRealtime());
            }
            k50Var.j = hic.Z(k50Var.e, k50Var.a());
            k50Var.h.a(0);
            if (!h50Var.j || h50Var.c()) {
                h50Var.a.play();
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
        h50 h50Var = this.t;
        if (h50Var.j) {
            return;
        }
        h50Var.j = true;
        k50 k50Var = h50Var.e;
        long b = h50Var.b();
        k50Var.w = k50Var.a();
        k50Var.b.getClass();
        k50Var.u = hic.T(SystemClock.elapsedRealtime());
        k50Var.x = b;
        h50Var.a.stop();
        h50Var.o = 0;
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
                    h30 h30Var = this.q;
                    if (h30Var.c()) {
                        ByteBuffer byteBuffer3 = h30Var.c[h30Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            h30Var.d(m30.a);
                            byteBuffer = h30Var.c[h30Var.a()];
                        }
                    } else {
                        byteBuffer = m30.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        h30 h30Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (h30Var2.c() && !h30Var2.d) {
                            h30Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        dj2 dj2Var = this.p;
        if (dj2Var != null) {
            dj2 dj2Var2 = this.o;
            if (dj2Var2 != null) {
                this.p = dj2Var2;
                this.o = null;
                dj2Var = dj2Var2;
            }
            try {
                this.p = this.p.c(((j50) this.r).c(i((dr4) dj2Var.d)));
            } catch (k10 e) {
                cqa.k(new p40(e, (dr4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        hs5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((m30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        h30 h30Var = this.q;
        if (h30Var != null) {
            te9 te9Var = h30Var.a;
            for (int i = 0; i < te9Var.d; i++) {
                m30 m30Var = (m30) te9Var.get(i);
                m30Var.c(k30.d);
                m30Var.reset();
            }
            h30Var.b.clear();
            h30Var.c = new ByteBuffer[0];
            i30 i30Var = i30.e;
            h30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            h50 h50Var = this.t;
            uk8 uk8Var = this.x;
            AudioTrack audioTrack = h50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(hic.h(uk8Var.a, 0.1f, 8.0f)).setPitch(hic.h(uk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bmd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            k50 k50Var = h50Var.e;
            k50Var.i = audioTrack.getPlaybackParams().getSpeed();
            k50Var.h.a(0);
            k50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new uk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(q10 q10Var) {
        if (q10Var.equals(this.r)) {
            return;
        }
        ((j50) this.r).d();
        this.r = q10Var;
        fc3 fc3Var = this.s;
        if (fc3Var != null) {
            j50 j50Var = (j50) q10Var;
            j50Var.f();
            cc6 cc6Var = j50Var.e;
            if (cc6Var == null) {
                cc6Var = new cc6(Thread.currentThread());
                j50Var.e = cc6Var;
            }
            cc6Var.a(fc3Var);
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
