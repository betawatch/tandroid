// default package

import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hj3 extends gj3 {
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
    public final dj3 f;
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
    public hj3(int i, hlc hlcVar, int i2, dj3 dj3Var, int i3, String str, int i4, boolean z) {
        super(i, hlcVar, i2);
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
        dj3 dj3Var2;
        gx4 gx4Var;
        boolean z5;
        String c;
        gx4 gx4Var2;
        int i11;
        int i12;
        float f;
        int i13;
        gx4 gx4Var3;
        int i14;
        int i15;
        int i16;
        this.f = dj3Var;
        boolean z6 = dj3Var.x0;
        zp9 zp9Var = dj3Var.m;
        zp9 zp9Var2 = dj3Var.o;
        int i17 = z6 ? 24 : 16;
        byte b2 = 0;
        this.M = false;
        if (z && (((i14 = (gx4Var3 = this.d).A) == -1 || i14 <= dj3Var.a) && ((i15 = gx4Var3.B) == -1 || i15 <= dj3Var.b))) {
            float f2 = gx4Var3.F;
            if ((f2 == -1.0f || f2 <= dj3Var.c) && ((i16 = gx4Var3.k) == -1 || i16 <= dj3Var.d)) {
                z2 = true;
                this.e = z2;
                if (z && (((i11 = (gx4Var2 = this.d).A) == -1 || i11 >= dj3Var.e) && ((i12 = gx4Var2.B) == -1 || i12 >= dj3Var.f))) {
                    f = gx4Var2.F;
                    if ((f != -1.0f || f >= dj3Var.g) && ((i13 = gx4Var2.k) == -1 || i13 >= dj3Var.h)) {
                        z3 = true;
                        this.h = z3;
                        this.n = hd9.c(i3, false);
                        gx4 gx4Var4 = this.d;
                        float f3 = gx4Var4.F;
                        this.r = f3 == -1.0f && f3 >= 10.0f;
                        this.s = gx4Var4.k;
                        this.w = gx4Var4.b();
                        i5 = 0;
                        while (true) {
                            i6 = zp9Var2.d;
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            if (i5 < i6) {
                                i8 = 0;
                                i5 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i8 = ij3.g(this.d, (String) zp9Var2.get(i5), false);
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
                        int i19 = dj3Var.p;
                        x98 x98Var = ij3.l;
                        this.I = (i18 == 0 && i18 == i19) ? Integer.MAX_VALUE : Integer.bitCount(i18 & i19);
                        int i20 = this.d.f;
                        this.K = (i20 == 0 && (i20 & 1) == 0) ? false : true;
                        this.L = ij3.g(this.d, str, ij3.h(str) != null);
                        gx4 gx4Var5 = this.d;
                        str2 = gx4Var5.t;
                        i9 = i3 & 384;
                        if (i9 == 256 && (c = i07.c(gx4Var5)) != null) {
                            str2 = c;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < zp9Var.d) {
                                if (str2 != null && str2.equals(zp9Var.get(i10))) {
                                    i7 = i10;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        this.x = i7;
                        this.J = ij3.f(this.d, dj3Var.n);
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
                            this.S = !z7 && rq2.h(this.d.L);
                            z4 = this.e;
                            dj3Var2 = this.f;
                            gx4Var = this.d;
                            if ((gx4Var.f & TLObject.FLAG_14) == 0 && hd9.c(i3, dj3Var2.B0) && (z4 || dj3Var2.w0)) {
                                b2 = (hd9.c(i3, false) || !this.h || !z4 || gx4Var.k == -1 || dj3Var2.G || dj3Var2.F || (i3 & i17) == 0) ? (byte) 1 : (byte) 2;
                            }
                            this.N = b2;
                        }
                        b = 0;
                        this.R = b;
                        this.S = !z7 && rq2.h(this.d.L);
                        z4 = this.e;
                        dj3Var2 = this.f;
                        gx4Var = this.d;
                        if ((gx4Var.f & TLObject.FLAG_14) == 0) {
                            if (hd9.c(i3, false)) {
                            }
                        }
                        this.N = b2;
                    }
                }
                z3 = false;
                this.h = z3;
                this.n = hd9.c(i3, false);
                gx4 gx4Var42 = this.d;
                float f32 = gx4Var42.F;
                this.r = f32 == -1.0f && f32 >= 10.0f;
                this.s = gx4Var42.k;
                this.w = gx4Var42.b();
                i5 = 0;
                while (true) {
                    i6 = zp9Var2.d;
                    i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i5 < i6) {
                    }
                    i5++;
                }
                this.y = i5;
                this.H = i8;
                int i182 = this.d.f;
                int i192 = dj3Var.p;
                x98 x98Var2 = ij3.l;
                this.I = (i182 == 0 && i182 == i192) ? Integer.MAX_VALUE : Integer.bitCount(i182 & i192);
                int i202 = this.d.f;
                this.K = (i202 == 0 && (i202 & 1) == 0) ? false : true;
                this.L = ij3.g(this.d, str, ij3.h(str) != null);
                gx4 gx4Var52 = this.d;
                str2 = gx4Var52.t;
                i9 = i3 & 384;
                if (i9 == 256) {
                    str2 = c;
                }
                i10 = 0;
                while (true) {
                    if (i10 < zp9Var.d) {
                    }
                    i10++;
                }
                this.x = i7;
                this.J = ij3.f(this.d, dj3Var.n);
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
                this.S = !z7 && rq2.h(this.d.L);
                z4 = this.e;
                dj3Var2 = this.f;
                gx4Var = this.d;
                if ((gx4Var.f & TLObject.FLAG_14) == 0) {
                }
                this.N = b2;
            }
        }
        z2 = false;
        this.e = z2;
        if (z) {
            f = gx4Var2.F;
            if (f != -1.0f) {
            }
            z3 = true;
            this.h = z3;
            this.n = hd9.c(i3, false);
            gx4 gx4Var422 = this.d;
            float f322 = gx4Var422.F;
            this.r = f322 == -1.0f && f322 >= 10.0f;
            this.s = gx4Var422.k;
            this.w = gx4Var422.b();
            i5 = 0;
            while (true) {
                i6 = zp9Var2.d;
                i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i5 < i6) {
                }
                i5++;
            }
            this.y = i5;
            this.H = i8;
            int i1822 = this.d.f;
            int i1922 = dj3Var.p;
            x98 x98Var22 = ij3.l;
            this.I = (i1822 == 0 && i1822 == i1922) ? Integer.MAX_VALUE : Integer.bitCount(i1822 & i1922);
            int i2022 = this.d.f;
            this.K = (i2022 == 0 && (i2022 & 1) == 0) ? false : true;
            this.L = ij3.g(this.d, str, ij3.h(str) != null);
            gx4 gx4Var522 = this.d;
            str2 = gx4Var522.t;
            i9 = i3 & 384;
            if (i9 == 256) {
            }
            i10 = 0;
            while (true) {
                if (i10 < zp9Var.d) {
                }
                i10++;
            }
            this.x = i7;
            this.J = ij3.f(this.d, dj3Var.n);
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
            this.S = !z7 && rq2.h(this.d.L);
            z4 = this.e;
            dj3Var2 = this.f;
            gx4Var = this.d;
            if ((gx4Var.f & TLObject.FLAG_14) == 0) {
            }
            this.N = b2;
        }
        z3 = false;
        this.h = z3;
        this.n = hd9.c(i3, false);
        gx4 gx4Var4222 = this.d;
        float f3222 = gx4Var4222.F;
        this.r = f3222 == -1.0f && f3222 >= 10.0f;
        this.s = gx4Var4222.k;
        this.w = gx4Var4222.b();
        i5 = 0;
        while (true) {
            i6 = zp9Var2.d;
            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i5 < i6) {
            }
            i5++;
        }
        this.y = i5;
        this.H = i8;
        int i18222 = this.d.f;
        int i19222 = dj3Var.p;
        x98 x98Var222 = ij3.l;
        this.I = (i18222 == 0 && i18222 == i19222) ? Integer.MAX_VALUE : Integer.bitCount(i18222 & i19222);
        int i20222 = this.d.f;
        this.K = (i20222 == 0 && (i20222 & 1) == 0) ? false : true;
        this.L = ij3.g(this.d, str, ij3.h(str) != null);
        gx4 gx4Var5222 = this.d;
        str2 = gx4Var5222.t;
        i9 = i3 & 384;
        if (i9 == 256) {
        }
        i10 = 0;
        while (true) {
            if (i10 < zp9Var.d) {
            }
            i10++;
        }
        this.x = i7;
        this.J = ij3.f(this.d, dj3Var.n);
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
        this.S = !z7 && rq2.h(this.d.L);
        z4 = this.e;
        dj3Var2 = this.f;
        gx4Var = this.d;
        if ((gx4Var.f & TLObject.FLAG_14) == 0) {
        }
        this.N = b2;
    }

    public static int c(hj3 hj3Var, hj3 hj3Var2) {
        gu2 d = gu2.a.d(hj3Var.n, hj3Var2.n);
        Integer valueOf = Integer.valueOf(hj3Var.y);
        Integer valueOf2 = Integer.valueOf(hj3Var2.y);
        gy7 gy7Var = gy7.c;
        return d.c(valueOf, valueOf2, gy7Var).a(hj3Var.H, hj3Var2.H).a(hj3Var.I, hj3Var2.I).c(Integer.valueOf(hj3Var.J), Integer.valueOf(hj3Var2.J), gy7Var).d(hj3Var.K, hj3Var2.K).a(hj3Var.L, hj3Var2.L).d(hj3Var.r, hj3Var2.r).d(hj3Var.e, hj3Var2.e).d(hj3Var.h, hj3Var2.h).c(Integer.valueOf(hj3Var.x), Integer.valueOf(hj3Var2.x), gy7Var).d(hj3Var.O, hj3Var2.O).d(hj3Var.Q, hj3Var2.Q).f();
    }

    @Override // gj3
    public final int a() {
        return this.N;
    }

    @Override // gj3
    public final boolean b(gj3 gj3Var) {
        hj3 hj3Var = (hj3) gj3Var;
        if (!this.M && !Objects.equals(this.T, hj3Var.T)) {
            return false;
        }
        this.f.getClass();
        return this.O == hj3Var.O && this.Q == hj3Var.Q;
    }
}
