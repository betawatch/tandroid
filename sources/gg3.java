// default package

import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gg3 extends fg3 {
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
    public final cg3 f;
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
    public gg3(int i, a0f a0fVar, int i2, cg3 cg3Var, int i3, String str, int i4, boolean z) {
        super(i, a0fVar, i2);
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
        cg3 cg3Var2;
        et4 et4Var;
        boolean z5;
        String c;
        et4 et4Var2;
        int i11;
        int i12;
        float f;
        int i13;
        et4 et4Var3;
        int i14;
        int i15;
        int i16;
        this.f = cg3Var;
        boolean z6 = cg3Var.x0;
        gj9 gj9Var = cg3Var.m;
        gj9 gj9Var2 = cg3Var.o;
        int i17 = z6 ? 24 : 16;
        byte b2 = 0;
        this.M = false;
        if (z && (((i14 = (et4Var3 = this.d).A) == -1 || i14 <= cg3Var.a) && ((i15 = et4Var3.B) == -1 || i15 <= cg3Var.b))) {
            float f2 = et4Var3.F;
            if ((f2 == -1.0f || f2 <= cg3Var.c) && ((i16 = et4Var3.k) == -1 || i16 <= cg3Var.d)) {
                z2 = true;
                this.e = z2;
                if (z && (((i11 = (et4Var2 = this.d).A) == -1 || i11 >= cg3Var.e) && ((i12 = et4Var2.B) == -1 || i12 >= cg3Var.f))) {
                    f = et4Var2.F;
                    if ((f != -1.0f || f >= cg3Var.g) && ((i13 = et4Var2.k) == -1 || i13 >= cg3Var.h)) {
                        z3 = true;
                        this.h = z3;
                        this.n = y69.c(i3, false);
                        et4 et4Var4 = this.d;
                        float f3 = et4Var4.F;
                        this.r = f3 == -1.0f && f3 >= 10.0f;
                        this.s = et4Var4.k;
                        this.w = et4Var4.b();
                        i5 = 0;
                        while (true) {
                            i6 = gj9Var2.d;
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            if (i5 < i6) {
                                i8 = 0;
                                i5 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i8 = hg3.g(this.d, (String) gj9Var2.get(i5), false);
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
                        int i19 = cg3Var.p;
                        q48 q48Var = hg3.l;
                        this.I = (i18 == 0 && i18 == i19) ? Integer.MAX_VALUE : Integer.bitCount(i18 & i19);
                        int i20 = this.d.f;
                        this.K = (i20 == 0 && (i20 & 1) == 0) ? false : true;
                        this.L = hg3.g(this.d, str, hg3.h(str) != null);
                        et4 et4Var5 = this.d;
                        str2 = et4Var5.t;
                        i9 = i3 & 384;
                        if (i9 == 256 && (c = yu6.c(et4Var5)) != null) {
                            str2 = c;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < gj9Var.d) {
                                if (str2 != null && str2.equals(gj9Var.get(i10))) {
                                    i7 = i10;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        this.x = i7;
                        this.J = hg3.f(this.d, cg3Var.n);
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
                            this.S = !z7 && xn2.h(this.d.L);
                            z4 = this.e;
                            cg3Var2 = this.f;
                            et4Var = this.d;
                            if ((et4Var.f & TLObject.FLAG_14) == 0 && y69.c(i3, cg3Var2.B0) && (z4 || cg3Var2.w0)) {
                                b2 = (y69.c(i3, false) || !this.h || !z4 || et4Var.k == -1 || cg3Var2.G || cg3Var2.F || (i3 & i17) == 0) ? (byte) 1 : (byte) 2;
                            }
                            this.N = b2;
                        }
                        b = 0;
                        this.R = b;
                        this.S = !z7 && xn2.h(this.d.L);
                        z4 = this.e;
                        cg3Var2 = this.f;
                        et4Var = this.d;
                        if ((et4Var.f & TLObject.FLAG_14) == 0) {
                            if (y69.c(i3, false)) {
                            }
                        }
                        this.N = b2;
                    }
                }
                z3 = false;
                this.h = z3;
                this.n = y69.c(i3, false);
                et4 et4Var42 = this.d;
                float f32 = et4Var42.F;
                this.r = f32 == -1.0f && f32 >= 10.0f;
                this.s = et4Var42.k;
                this.w = et4Var42.b();
                i5 = 0;
                while (true) {
                    i6 = gj9Var2.d;
                    i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i5 < i6) {
                    }
                    i5++;
                }
                this.y = i5;
                this.H = i8;
                int i182 = this.d.f;
                int i192 = cg3Var.p;
                q48 q48Var2 = hg3.l;
                this.I = (i182 == 0 && i182 == i192) ? Integer.MAX_VALUE : Integer.bitCount(i182 & i192);
                int i202 = this.d.f;
                this.K = (i202 == 0 && (i202 & 1) == 0) ? false : true;
                this.L = hg3.g(this.d, str, hg3.h(str) != null);
                et4 et4Var52 = this.d;
                str2 = et4Var52.t;
                i9 = i3 & 384;
                if (i9 == 256) {
                    str2 = c;
                }
                i10 = 0;
                while (true) {
                    if (i10 < gj9Var.d) {
                    }
                    i10++;
                }
                this.x = i7;
                this.J = hg3.f(this.d, cg3Var.n);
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
                this.S = !z7 && xn2.h(this.d.L);
                z4 = this.e;
                cg3Var2 = this.f;
                et4Var = this.d;
                if ((et4Var.f & TLObject.FLAG_14) == 0) {
                }
                this.N = b2;
            }
        }
        z2 = false;
        this.e = z2;
        if (z) {
            f = et4Var2.F;
            if (f != -1.0f) {
            }
            z3 = true;
            this.h = z3;
            this.n = y69.c(i3, false);
            et4 et4Var422 = this.d;
            float f322 = et4Var422.F;
            this.r = f322 == -1.0f && f322 >= 10.0f;
            this.s = et4Var422.k;
            this.w = et4Var422.b();
            i5 = 0;
            while (true) {
                i6 = gj9Var2.d;
                i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i5 < i6) {
                }
                i5++;
            }
            this.y = i5;
            this.H = i8;
            int i1822 = this.d.f;
            int i1922 = cg3Var.p;
            q48 q48Var22 = hg3.l;
            this.I = (i1822 == 0 && i1822 == i1922) ? Integer.MAX_VALUE : Integer.bitCount(i1822 & i1922);
            int i2022 = this.d.f;
            this.K = (i2022 == 0 && (i2022 & 1) == 0) ? false : true;
            this.L = hg3.g(this.d, str, hg3.h(str) != null);
            et4 et4Var522 = this.d;
            str2 = et4Var522.t;
            i9 = i3 & 384;
            if (i9 == 256) {
            }
            i10 = 0;
            while (true) {
                if (i10 < gj9Var.d) {
                }
                i10++;
            }
            this.x = i7;
            this.J = hg3.f(this.d, cg3Var.n);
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
            this.S = !z7 && xn2.h(this.d.L);
            z4 = this.e;
            cg3Var2 = this.f;
            et4Var = this.d;
            if ((et4Var.f & TLObject.FLAG_14) == 0) {
            }
            this.N = b2;
        }
        z3 = false;
        this.h = z3;
        this.n = y69.c(i3, false);
        et4 et4Var4222 = this.d;
        float f3222 = et4Var4222.F;
        this.r = f3222 == -1.0f && f3222 >= 10.0f;
        this.s = et4Var4222.k;
        this.w = et4Var4222.b();
        i5 = 0;
        while (true) {
            i6 = gj9Var2.d;
            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i5 < i6) {
            }
            i5++;
        }
        this.y = i5;
        this.H = i8;
        int i18222 = this.d.f;
        int i19222 = cg3Var.p;
        q48 q48Var222 = hg3.l;
        this.I = (i18222 == 0 && i18222 == i19222) ? Integer.MAX_VALUE : Integer.bitCount(i18222 & i19222);
        int i20222 = this.d.f;
        this.K = (i20222 == 0 && (i20222 & 1) == 0) ? false : true;
        this.L = hg3.g(this.d, str, hg3.h(str) != null);
        et4 et4Var5222 = this.d;
        str2 = et4Var5222.t;
        i9 = i3 & 384;
        if (i9 == 256) {
        }
        i10 = 0;
        while (true) {
            if (i10 < gj9Var.d) {
            }
            i10++;
        }
        this.x = i7;
        this.J = hg3.f(this.d, cg3Var.n);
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
        this.S = !z7 && xn2.h(this.d.L);
        z4 = this.e;
        cg3Var2 = this.f;
        et4Var = this.d;
        if ((et4Var.f & TLObject.FLAG_14) == 0) {
        }
        this.N = b2;
    }

    public static int c(gg3 gg3Var, gg3 gg3Var2) {
        mr2 d = mr2.a.d(gg3Var.n, gg3Var2.n);
        Integer valueOf = Integer.valueOf(gg3Var.y);
        Integer valueOf2 = Integer.valueOf(gg3Var2.y);
        qs7 qs7Var = qs7.c;
        return d.c(valueOf, valueOf2, qs7Var).a(gg3Var.H, gg3Var2.H).a(gg3Var.I, gg3Var2.I).c(Integer.valueOf(gg3Var.J), Integer.valueOf(gg3Var2.J), qs7Var).d(gg3Var.K, gg3Var2.K).a(gg3Var.L, gg3Var2.L).d(gg3Var.r, gg3Var2.r).d(gg3Var.e, gg3Var2.e).d(gg3Var.h, gg3Var2.h).c(Integer.valueOf(gg3Var.x), Integer.valueOf(gg3Var2.x), qs7Var).d(gg3Var.O, gg3Var2.O).d(gg3Var.Q, gg3Var2.Q).f();
    }

    @Override // fg3
    public final int a() {
        return this.N;
    }

    @Override // fg3
    public final boolean b(fg3 fg3Var) {
        gg3 gg3Var = (gg3) fg3Var;
        if (!this.M && !Objects.equals(this.T, gg3Var.T)) {
            return false;
        }
        this.f.getClass();
        return this.O == gg3Var.O && this.Q == gg3Var.Q;
    }
}
