// default package

import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lf3 extends kf3 {
    public final int E;
    public final int F;
    public final int G;
    public final boolean H;
    public final int I;
    public final boolean J;
    public final byte K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final byte O;
    public final boolean P;
    public final String Q;
    public final boolean e;
    public final hf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0119 A[EDGE_INSN: B:162:0x0119->B:84:0x0119 BREAK  A[LOOP:1: B:77:0x0104->B:160:0x0116], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lf3(int i, r7c r7cVar, int i2, hf3 hf3Var, int i3, String str, int i4, boolean z) {
        super(i, r7cVar, i2);
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        boolean z4;
        byte b;
        boolean z5;
        boolean z6;
        hf3 hf3Var2;
        er4 er4Var;
        boolean z7;
        String c;
        int i11;
        er4 er4Var2;
        int i12;
        int i13;
        float f;
        int i14;
        er4 er4Var3;
        int i15;
        int i16;
        int i17;
        this.f = hf3Var;
        boolean z8 = hf3Var.x0;
        te9 te9Var = hf3Var.m;
        te9 te9Var2 = hf3Var.o;
        int i18 = z8 ? 24 : 16;
        byte b2 = 0;
        this.J = false;
        if (z && (((i15 = (er4Var3 = this.d).A) == -1 || i15 <= hf3Var.a) && ((i16 = er4Var3.B) == -1 || i16 <= hf3Var.b))) {
            float f2 = er4Var3.F;
            if ((f2 == -1.0f || f2 <= hf3Var.c) && ((i17 = er4Var3.k) == -1 || i17 <= hf3Var.d)) {
                z2 = true;
                this.e = z2;
                if (z && (((i12 = (er4Var2 = this.d).A) == -1 || i12 >= hf3Var.e) && ((i13 = er4Var2.B) == -1 || i13 >= hf3Var.f))) {
                    f = er4Var2.F;
                    if ((f != -1.0f || f >= hf3Var.g) && ((i14 = er4Var2.k) == -1 || i14 >= hf3Var.h)) {
                        z3 = true;
                        this.h = z3;
                        this.n = x07.c(i3, false);
                        er4 er4Var4 = this.d;
                        float f3 = er4Var4.F;
                        this.r = f3 == -1.0f && f3 >= 10.0f;
                        this.s = er4Var4.k;
                        int i19 = er4Var4.A;
                        this.w = (i19 != -1 || (i11 = er4Var4.B) == -1) ? -1 : i19 * i11;
                        i5 = 0;
                        while (true) {
                            i6 = te9Var2.d;
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            if (i5 < i6) {
                                i8 = 0;
                                i5 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i8 = mf3.g(this.d, (String) te9Var2.get(i5), false);
                                if (i8 > 0) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        this.y = i5;
                        this.E = i8;
                        int i20 = this.d.f;
                        int i21 = hf3Var.p;
                        cz7 cz7Var = mf3.l;
                        this.F = (i20 == 0 && i20 == i21) ? Integer.MAX_VALUE : Integer.bitCount(i20 & i21);
                        int i22 = this.d.f;
                        this.H = (i22 == 0 && (i22 & 1) == 0) ? false : true;
                        this.I = mf3.g(this.d, str, mf3.h(str) != null);
                        er4 er4Var5 = this.d;
                        str2 = er4Var5.t;
                        i9 = i3 & 384;
                        if (i9 == 256 && (c = wq6.c(er4Var5)) != null) {
                            str2 = c;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < te9Var.d) {
                                if (str2 != null && str2.equals(te9Var.get(i10))) {
                                    i7 = i10;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        this.x = i7;
                        this.G = mf3.f(this.d, hf3Var.n);
                        this.L = i9 != 128 || i9 == 256;
                        z4 = i9 != 128;
                        this.M = z4;
                        this.N = (i3 & 64) != 64;
                        this.Q = str2;
                        if (str2 != null) {
                            b = 4;
                            switch (str2.hashCode()) {
                                case -1851077871:
                                    if (str2.equals("video/dolby-vision")) {
                                        z7 = false;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case -1662735862:
                                    if (str2.equals("video/av01")) {
                                        z7 = true;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case -1662541442:
                                    if (str2.equals("video/hevc")) {
                                        z7 = 2;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case 1331836730:
                                    if (str2.equals("video/avc")) {
                                        z7 = 3;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case 1599127257:
                                    if (str2.equals("video/x-vnd.on2.vp9")) {
                                        z7 = 4;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                default:
                                    z7 = -1;
                                    break;
                            }
                            switch (z7) {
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
                            this.O = b;
                            if (z4) {
                                tn2 tn2Var = this.d.L;
                                if (tn2Var != null) {
                                    int i23 = tn2Var.c;
                                    if (i23 == 7 || i23 == 6) {
                                        z5 = true;
                                        this.P = z5;
                                        z6 = this.e;
                                        hf3Var2 = this.f;
                                        er4Var = this.d;
                                        if ((er4Var.f & TLObject.FLAG_14) == 0 && x07.c(i3, hf3Var2.B0) && (z6 || hf3Var2.w0)) {
                                            b2 = (x07.c(i3, false) || !this.h || !z6 || er4Var.k == -1 || hf3Var2.G || hf3Var2.F || (i3 & i18) == 0) ? (byte) 1 : (byte) 2;
                                        }
                                        this.K = b2;
                                    }
                                } else {
                                    tn2 tn2Var2 = tn2.h;
                                }
                            }
                            z5 = false;
                            this.P = z5;
                            z6 = this.e;
                            hf3Var2 = this.f;
                            er4Var = this.d;
                            if ((er4Var.f & TLObject.FLAG_14) == 0) {
                                if (x07.c(i3, false)) {
                                }
                            }
                            this.K = b2;
                        }
                        b = 0;
                        this.O = b;
                        if (z4) {
                        }
                        z5 = false;
                        this.P = z5;
                        z6 = this.e;
                        hf3Var2 = this.f;
                        er4Var = this.d;
                        if ((er4Var.f & TLObject.FLAG_14) == 0) {
                        }
                        this.K = b2;
                    }
                }
                z3 = false;
                this.h = z3;
                this.n = x07.c(i3, false);
                er4 er4Var42 = this.d;
                float f32 = er4Var42.F;
                this.r = f32 == -1.0f && f32 >= 10.0f;
                this.s = er4Var42.k;
                int i192 = er4Var42.A;
                this.w = (i192 != -1 || (i11 = er4Var42.B) == -1) ? -1 : i192 * i11;
                i5 = 0;
                while (true) {
                    i6 = te9Var2.d;
                    i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i5 < i6) {
                    }
                    i5++;
                }
                this.y = i5;
                this.E = i8;
                int i202 = this.d.f;
                int i212 = hf3Var.p;
                cz7 cz7Var2 = mf3.l;
                this.F = (i202 == 0 && i202 == i212) ? Integer.MAX_VALUE : Integer.bitCount(i202 & i212);
                int i222 = this.d.f;
                this.H = (i222 == 0 && (i222 & 1) == 0) ? false : true;
                this.I = mf3.g(this.d, str, mf3.h(str) != null);
                er4 er4Var52 = this.d;
                str2 = er4Var52.t;
                i9 = i3 & 384;
                if (i9 == 256) {
                    str2 = c;
                }
                i10 = 0;
                while (true) {
                    if (i10 < te9Var.d) {
                    }
                    i10++;
                }
                this.x = i7;
                this.G = mf3.f(this.d, hf3Var.n);
                this.L = i9 != 128 || i9 == 256;
                if (i9 != 128) {
                }
                this.M = z4;
                this.N = (i3 & 64) != 64;
                this.Q = str2;
                if (str2 != null) {
                }
                b = 0;
                this.O = b;
                if (z4) {
                }
                z5 = false;
                this.P = z5;
                z6 = this.e;
                hf3Var2 = this.f;
                er4Var = this.d;
                if ((er4Var.f & TLObject.FLAG_14) == 0) {
                }
                this.K = b2;
            }
        }
        z2 = false;
        this.e = z2;
        if (z) {
            f = er4Var2.F;
            if (f != -1.0f) {
            }
            z3 = true;
            this.h = z3;
            this.n = x07.c(i3, false);
            er4 er4Var422 = this.d;
            float f322 = er4Var422.F;
            this.r = f322 == -1.0f && f322 >= 10.0f;
            this.s = er4Var422.k;
            int i1922 = er4Var422.A;
            this.w = (i1922 != -1 || (i11 = er4Var422.B) == -1) ? -1 : i1922 * i11;
            i5 = 0;
            while (true) {
                i6 = te9Var2.d;
                i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i5 < i6) {
                }
                i5++;
            }
            this.y = i5;
            this.E = i8;
            int i2022 = this.d.f;
            int i2122 = hf3Var.p;
            cz7 cz7Var22 = mf3.l;
            this.F = (i2022 == 0 && i2022 == i2122) ? Integer.MAX_VALUE : Integer.bitCount(i2022 & i2122);
            int i2222 = this.d.f;
            this.H = (i2222 == 0 && (i2222 & 1) == 0) ? false : true;
            this.I = mf3.g(this.d, str, mf3.h(str) != null);
            er4 er4Var522 = this.d;
            str2 = er4Var522.t;
            i9 = i3 & 384;
            if (i9 == 256) {
            }
            i10 = 0;
            while (true) {
                if (i10 < te9Var.d) {
                }
                i10++;
            }
            this.x = i7;
            this.G = mf3.f(this.d, hf3Var.n);
            this.L = i9 != 128 || i9 == 256;
            if (i9 != 128) {
            }
            this.M = z4;
            this.N = (i3 & 64) != 64;
            this.Q = str2;
            if (str2 != null) {
            }
            b = 0;
            this.O = b;
            if (z4) {
            }
            z5 = false;
            this.P = z5;
            z6 = this.e;
            hf3Var2 = this.f;
            er4Var = this.d;
            if ((er4Var.f & TLObject.FLAG_14) == 0) {
            }
            this.K = b2;
        }
        z3 = false;
        this.h = z3;
        this.n = x07.c(i3, false);
        er4 er4Var4222 = this.d;
        float f3222 = er4Var4222.F;
        this.r = f3222 == -1.0f && f3222 >= 10.0f;
        this.s = er4Var4222.k;
        int i19222 = er4Var4222.A;
        this.w = (i19222 != -1 || (i11 = er4Var4222.B) == -1) ? -1 : i19222 * i11;
        i5 = 0;
        while (true) {
            i6 = te9Var2.d;
            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i5 < i6) {
            }
            i5++;
        }
        this.y = i5;
        this.E = i8;
        int i20222 = this.d.f;
        int i21222 = hf3Var.p;
        cz7 cz7Var222 = mf3.l;
        this.F = (i20222 == 0 && i20222 == i21222) ? Integer.MAX_VALUE : Integer.bitCount(i20222 & i21222);
        int i22222 = this.d.f;
        this.H = (i22222 == 0 && (i22222 & 1) == 0) ? false : true;
        this.I = mf3.g(this.d, str, mf3.h(str) != null);
        er4 er4Var5222 = this.d;
        str2 = er4Var5222.t;
        i9 = i3 & 384;
        if (i9 == 256) {
        }
        i10 = 0;
        while (true) {
            if (i10 < te9Var.d) {
            }
            i10++;
        }
        this.x = i7;
        this.G = mf3.f(this.d, hf3Var.n);
        this.L = i9 != 128 || i9 == 256;
        if (i9 != 128) {
        }
        this.M = z4;
        this.N = (i3 & 64) != 64;
        this.Q = str2;
        if (str2 != null) {
        }
        b = 0;
        this.O = b;
        if (z4) {
        }
        z5 = false;
        this.P = z5;
        z6 = this.e;
        hf3Var2 = this.f;
        er4Var = this.d;
        if ((er4Var.f & TLObject.FLAG_14) == 0) {
        }
        this.K = b2;
    }

    public static int c(lf3 lf3Var, lf3 lf3Var2) {
        gr2 c = gr2.a.c(lf3Var.n, lf3Var2.n);
        Integer valueOf = Integer.valueOf(lf3Var.y);
        Integer valueOf2 = Integer.valueOf(lf3Var2.y);
        so7 so7Var = so7.c;
        return c.b(valueOf, valueOf2, so7Var).a(lf3Var.E, lf3Var2.E).a(lf3Var.F, lf3Var2.F).b(Integer.valueOf(lf3Var.G), Integer.valueOf(lf3Var2.G), so7Var).c(lf3Var.H, lf3Var2.H).a(lf3Var.I, lf3Var2.I).c(lf3Var.r, lf3Var2.r).c(lf3Var.e, lf3Var2.e).c(lf3Var.h, lf3Var2.h).b(Integer.valueOf(lf3Var.x), Integer.valueOf(lf3Var2.x), so7Var).c(lf3Var.L, lf3Var2.L).c(lf3Var.N, lf3Var2.N).e();
    }

    @Override // kf3
    public final int a() {
        return this.K;
    }

    @Override // kf3
    public final boolean b(kf3 kf3Var) {
        lf3 lf3Var = (lf3) kf3Var;
        if (!this.J && !Objects.equals(this.Q, lf3Var.Q)) {
            return false;
        }
        this.f.getClass();
        return this.L == lf3Var.L && this.N == lf3Var.N;
    }
}
