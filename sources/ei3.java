// default package

import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ei3 extends di3 {
    public final int H;
    public final int I;
    public final int J;
    public final boolean K;
    public final int L;
    public final boolean M;
    public final byte N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final byte R;
    public final boolean S;
    public final String T;
    public final boolean e;
    public final ai3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0112 A[EDGE_INSN: B:152:0x0112->B:79:0x0112 BREAK  A[LOOP:1: B:72:0x00fd->B:150:0x010f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ei3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3, String str, int i4, boolean z) {
        super(i, nkcVar, i2);
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        byte b;
        boolean z4;
        ai3 ai3Var2;
        ew4 ew4Var;
        boolean z5;
        String c;
        ew4 ew4Var2;
        int i11;
        int i12;
        float f;
        int i13;
        ew4 ew4Var3;
        int i14;
        int i15;
        int i16;
        this.f = ai3Var;
        boolean z6 = ai3Var.x0;
        hp9 hp9Var = ai3Var.m;
        hp9 hp9Var2 = ai3Var.o;
        int i17 = z6 ? 24 : 16;
        byte b2 = 0;
        this.M = false;
        if (z && (((i14 = (ew4Var3 = this.d).A) == -1 || i14 <= ai3Var.a) && ((i15 = ew4Var3.B) == -1 || i15 <= ai3Var.b))) {
            float f2 = ew4Var3.F;
            if ((f2 == -1.0f || f2 <= ai3Var.c) && ((i16 = ew4Var3.k) == -1 || i16 <= ai3Var.d)) {
                z2 = true;
                this.e = z2;
                if (z && (((i11 = (ew4Var2 = this.d).A) == -1 || i11 >= ai3Var.e) && ((i12 = ew4Var2.B) == -1 || i12 >= ai3Var.f))) {
                    f = ew4Var2.F;
                    if ((f != -1.0f || f >= ai3Var.g) && ((i13 = ew4Var2.k) == -1 || i13 >= ai3Var.h)) {
                        z3 = true;
                        this.h = z3;
                        this.n = le9.d(i3, false);
                        ew4 ew4Var4 = this.d;
                        float f3 = ew4Var4.F;
                        this.r = f3 == -1.0f && f3 >= 10.0f;
                        this.s = ew4Var4.k;
                        this.w = ew4Var4.b();
                        i5 = 0;
                        while (true) {
                            i6 = hp9Var2.d;
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            if (i5 < i6) {
                                i8 = 0;
                                i5 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i8 = fi3.g(this.d, (String) hp9Var2.get(i5), false);
                                if (i8 > 0) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        this.y = i5;
                        this.H = i8;
                        int i18 = this.d.f;
                        int i19 = ai3Var.p;
                        f98 f98Var = fi3.l;
                        this.I = (i18 == 0 && i18 == i19) ? Integer.MAX_VALUE : Integer.bitCount(i18 & i19);
                        int i20 = this.d.f;
                        this.K = (i20 == 0 && (i20 & 1) == 0) ? false : true;
                        this.L = fi3.g(this.d, str, fi3.h(str) != null);
                        ew4 ew4Var5 = this.d;
                        str2 = ew4Var5.t;
                        i9 = i3 & 384;
                        if (i9 == 256 && (c = mz6.c(ew4Var5)) != null) {
                            str2 = c;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < hp9Var.d) {
                                if (str2 != null && str2.equals(hp9Var.get(i10))) {
                                    i7 = i10;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        this.x = i7;
                        this.J = fi3.f(this.d, ai3Var.n);
                        this.O = i9 != 128 || i9 == 256;
                        boolean z7 = i9 != 128;
                        this.P = z7;
                        this.Q = (i3 & 64) != 64;
                        this.T = str2;
                        if (str2 != null) {
                            b = 4;
                            switch (str2.hashCode()) {
                                case -1851077871:
                                    if (str2.equals("video/dolby-vision")) {
                                        z5 = false;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case -1662735862:
                                    if (str2.equals("video/av01")) {
                                        z5 = true;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case -1662541442:
                                    if (str2.equals("video/hevc")) {
                                        z5 = 2;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 1331836730:
                                    if (str2.equals("video/avc")) {
                                        z5 = 3;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 1599127257:
                                    if (str2.equals("video/x-vnd.on2.vp9")) {
                                        z5 = 4;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                default:
                                    z5 = -1;
                                    break;
                            }
                            switch (z5) {
                                case false:
                                    b = 5;
                                    break;
                                case true:
                                    b = 3;
                                    break;
                                case true:
                                    b = 1;
                                    break;
                                case true:
                                    b = 2;
                                    break;
                            }
                            this.R = b;
                            this.S = !z7 && rp2.h(this.d.L);
                            z4 = this.e;
                            ai3Var2 = this.f;
                            ew4Var = this.d;
                            if ((ew4Var.f & TLObject.FLAG_14) == 0 && le9.d(i3, ai3Var2.B0) && (z4 || ai3Var2.w0)) {
                                b2 = (le9.d(i3, false) || !this.h || !z4 || ew4Var.k == -1 || ai3Var2.G || ai3Var2.F || (i3 & i17) == 0) ? (byte) 1 : (byte) 2;
                            }
                            this.N = b2;
                        }
                        b = 0;
                        this.R = b;
                        this.S = !z7 && rp2.h(this.d.L);
                        z4 = this.e;
                        ai3Var2 = this.f;
                        ew4Var = this.d;
                        if ((ew4Var.f & TLObject.FLAG_14) == 0) {
                            if (le9.d(i3, false)) {
                            }
                        }
                        this.N = b2;
                    }
                }
                z3 = false;
                this.h = z3;
                this.n = le9.d(i3, false);
                ew4 ew4Var42 = this.d;
                float f32 = ew4Var42.F;
                this.r = f32 == -1.0f && f32 >= 10.0f;
                this.s = ew4Var42.k;
                this.w = ew4Var42.b();
                i5 = 0;
                while (true) {
                    i6 = hp9Var2.d;
                    i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i5 < i6) {
                    }
                    i5++;
                }
                this.y = i5;
                this.H = i8;
                int i182 = this.d.f;
                int i192 = ai3Var.p;
                f98 f98Var2 = fi3.l;
                this.I = (i182 == 0 && i182 == i192) ? Integer.MAX_VALUE : Integer.bitCount(i182 & i192);
                int i202 = this.d.f;
                this.K = (i202 == 0 && (i202 & 1) == 0) ? false : true;
                this.L = fi3.g(this.d, str, fi3.h(str) != null);
                ew4 ew4Var52 = this.d;
                str2 = ew4Var52.t;
                i9 = i3 & 384;
                if (i9 == 256) {
                    str2 = c;
                }
                i10 = 0;
                while (true) {
                    if (i10 < hp9Var.d) {
                    }
                    i10++;
                }
                this.x = i7;
                this.J = fi3.f(this.d, ai3Var.n);
                this.O = i9 != 128 || i9 == 256;
                if (i9 != 128) {
                }
                this.P = z7;
                this.Q = (i3 & 64) != 64;
                this.T = str2;
                if (str2 != null) {
                }
                b = 0;
                this.R = b;
                this.S = !z7 && rp2.h(this.d.L);
                z4 = this.e;
                ai3Var2 = this.f;
                ew4Var = this.d;
                if ((ew4Var.f & TLObject.FLAG_14) == 0) {
                }
                this.N = b2;
            }
        }
        z2 = false;
        this.e = z2;
        if (z) {
            f = ew4Var2.F;
            if (f != -1.0f) {
            }
            z3 = true;
            this.h = z3;
            this.n = le9.d(i3, false);
            ew4 ew4Var422 = this.d;
            float f322 = ew4Var422.F;
            this.r = f322 == -1.0f && f322 >= 10.0f;
            this.s = ew4Var422.k;
            this.w = ew4Var422.b();
            i5 = 0;
            while (true) {
                i6 = hp9Var2.d;
                i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i5 < i6) {
                }
                i5++;
            }
            this.y = i5;
            this.H = i8;
            int i1822 = this.d.f;
            int i1922 = ai3Var.p;
            f98 f98Var22 = fi3.l;
            this.I = (i1822 == 0 && i1822 == i1922) ? Integer.MAX_VALUE : Integer.bitCount(i1822 & i1922);
            int i2022 = this.d.f;
            this.K = (i2022 == 0 && (i2022 & 1) == 0) ? false : true;
            this.L = fi3.g(this.d, str, fi3.h(str) != null);
            ew4 ew4Var522 = this.d;
            str2 = ew4Var522.t;
            i9 = i3 & 384;
            if (i9 == 256) {
            }
            i10 = 0;
            while (true) {
                if (i10 < hp9Var.d) {
                }
                i10++;
            }
            this.x = i7;
            this.J = fi3.f(this.d, ai3Var.n);
            this.O = i9 != 128 || i9 == 256;
            if (i9 != 128) {
            }
            this.P = z7;
            this.Q = (i3 & 64) != 64;
            this.T = str2;
            if (str2 != null) {
            }
            b = 0;
            this.R = b;
            this.S = !z7 && rp2.h(this.d.L);
            z4 = this.e;
            ai3Var2 = this.f;
            ew4Var = this.d;
            if ((ew4Var.f & TLObject.FLAG_14) == 0) {
            }
            this.N = b2;
        }
        z3 = false;
        this.h = z3;
        this.n = le9.d(i3, false);
        ew4 ew4Var4222 = this.d;
        float f3222 = ew4Var4222.F;
        this.r = f3222 == -1.0f && f3222 >= 10.0f;
        this.s = ew4Var4222.k;
        this.w = ew4Var4222.b();
        i5 = 0;
        while (true) {
            i6 = hp9Var2.d;
            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i5 < i6) {
            }
            i5++;
        }
        this.y = i5;
        this.H = i8;
        int i18222 = this.d.f;
        int i19222 = ai3Var.p;
        f98 f98Var222 = fi3.l;
        this.I = (i18222 == 0 && i18222 == i19222) ? Integer.MAX_VALUE : Integer.bitCount(i18222 & i19222);
        int i20222 = this.d.f;
        this.K = (i20222 == 0 && (i20222 & 1) == 0) ? false : true;
        this.L = fi3.g(this.d, str, fi3.h(str) != null);
        ew4 ew4Var5222 = this.d;
        str2 = ew4Var5222.t;
        i9 = i3 & 384;
        if (i9 == 256) {
        }
        i10 = 0;
        while (true) {
            if (i10 < hp9Var.d) {
            }
            i10++;
        }
        this.x = i7;
        this.J = fi3.f(this.d, ai3Var.n);
        this.O = i9 != 128 || i9 == 256;
        if (i9 != 128) {
        }
        this.P = z7;
        this.Q = (i3 & 64) != 64;
        this.T = str2;
        if (str2 != null) {
        }
        b = 0;
        this.R = b;
        this.S = !z7 && rp2.h(this.d.L);
        z4 = this.e;
        ai3Var2 = this.f;
        ew4Var = this.d;
        if ((ew4Var.f & TLObject.FLAG_14) == 0) {
        }
        this.N = b2;
    }

    public static int c(ei3 ei3Var, ei3 ei3Var2) {
        ft2 d = ft2.a.d(ei3Var.n, ei3Var2.n);
        Integer valueOf = Integer.valueOf(ei3Var.y);
        Integer valueOf2 = Integer.valueOf(ei3Var2.y);
        jx7 jx7Var = jx7.c;
        return d.c(valueOf, valueOf2, jx7Var).a(ei3Var.H, ei3Var2.H).a(ei3Var.I, ei3Var2.I).c(Integer.valueOf(ei3Var.J), Integer.valueOf(ei3Var2.J), jx7Var).d(ei3Var.K, ei3Var2.K).a(ei3Var.L, ei3Var2.L).d(ei3Var.r, ei3Var2.r).d(ei3Var.e, ei3Var2.e).d(ei3Var.h, ei3Var2.h).c(Integer.valueOf(ei3Var.x), Integer.valueOf(ei3Var2.x), jx7Var).d(ei3Var.O, ei3Var2.O).d(ei3Var.Q, ei3Var2.Q).f();
    }

    @Override // di3
    public final int a() {
        return this.N;
    }

    @Override // di3
    public final boolean b(di3 di3Var) {
        ei3 ei3Var = (ei3) di3Var;
        if (!this.M && !Objects.equals(this.T, ei3Var.T)) {
            return false;
        }
        this.f.getClass();
        return this.O == ei3Var.O && this.Q == ei3Var.Q;
    }
}
