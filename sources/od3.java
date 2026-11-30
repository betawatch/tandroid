// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class od3 extends vd3 implements Comparable {
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final boolean I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final byte e;
    public final boolean f;
    public final String h;
    public final sd3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public od3(int i, r5c r5cVar, int i2, sd3 sd3Var, int i3, boolean z, nd3 nd3Var, int i4) {
        super(i, r5cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        np4 np4Var;
        boolean z3;
        sd3 sd3Var2;
        boolean z4;
        y5c y5cVar;
        boolean z5;
        this.n = sd3Var;
        boolean z6 = sd3Var.z0;
        yc9 yc9Var = sd3Var.v;
        yc9 yc9Var2 = sd3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = xd3.h(this.d.d);
        this.r = uv6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = yc9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = xd3.g(this.d, (String) yc9Var2.get(i11), false);
                if (i6 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.w = i11;
        this.s = i6;
        int i13 = this.d.f;
        int i14 = sd3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = xd3.f(this.d, sd3Var.r);
        np4 np4Var2 = this.d;
        int i15 = np4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (np4Var2.e & 1) != 0;
        String str = np4Var2.t;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        z5 = false;
                        break;
                    }
                    z5 = -1;
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        z5 = true;
                        break;
                    }
                    z5 = -1;
                    break;
                case 1504698186:
                    if (str.equals("audio/iamf")) {
                        z5 = 2;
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
                case true:
                case true:
                    z2 = true;
                    break;
            }
            this.P = z2;
            int i16 = np4Var2.N;
            this.J = i16;
            this.K = np4Var2.P;
            int i17 = np4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= sd3Var.u) && (i16 == -1 || i16 <= sd3Var.t) && nd3Var.apply(np4Var2);
            I = egc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = xd3.g(this.d, I[i7], false);
                    if (i8 <= 0) {
                        i7++;
                    }
                } else {
                    i8 = 0;
                    i7 = Integer.MAX_VALUE;
                }
            }
            this.G = i7;
            this.H = i8;
            i9 = 0;
            while (true) {
                if (i9 < yc9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(yc9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            np4Var = this.d;
            z3 = this.f;
            sd3Var2 = this.n;
            z4 = sd3Var2.B0;
            y5cVar = sd3Var2.w;
            if (uv6.c(i3, z4) && ((z3 || sd3Var2.y0) && (y5cVar.a != 2 || xd3.j(sd3Var2, i3, np4Var)))) {
                b = (uv6.c(i3, false) || !z3 || np4Var.k == -1 || sd3Var2.G || sd3Var2.F || (!sd3Var2.C0 && z) || y5cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = np4Var2.N;
        this.J = i162;
        this.K = np4Var2.P;
        int i172 = np4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= sd3Var.u) && (i162 == -1 || i162 <= sd3Var.t) && nd3Var.apply(np4Var2);
        I = egc.I();
        i7 = 0;
        while (true) {
            if (i7 >= I.length) {
            }
            i7++;
        }
        this.G = i7;
        this.H = i8;
        i9 = 0;
        while (true) {
            if (i9 < yc9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        np4Var = this.d;
        z3 = this.f;
        sd3Var2 = this.n;
        z4 = sd3Var2.B0;
        y5cVar = sd3Var2.w;
        if (uv6.c(i3, z4)) {
            if (uv6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // vd3
    public final int a() {
        return this.e;
    }

    @Override // vd3
    public final boolean b(vd3 vd3Var) {
        int i;
        String str;
        od3 od3Var = (od3) vd3Var;
        np4 np4Var = od3Var.d;
        this.n.getClass();
        np4 np4Var2 = this.d;
        int i2 = np4Var2.N;
        if (i2 == -1 || i2 != np4Var.N) {
            return false;
        }
        return (this.E || ((str = np4Var2.t) != null && TextUtils.equals(str, np4Var.t))) && (i = np4Var2.P) != -1 && i == np4Var.P && this.N == od3Var.N && this.O == od3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(od3 od3Var) {
        hx7 hx7Var;
        hx7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = xd3.l;
            hx7Var = a;
        } else {
            hx7 hx7Var2 = xd3.l;
            hx7Var = hx7Var2;
            a = hx7Var2.a();
        }
        boolean z3 = od3Var.r;
        int i = od3Var.L;
        zp2 c = zp2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(od3Var.w);
        cn7 cn7Var = cn7.c;
        zp2 b = c.b(valueOf, valueOf2, cn7Var).a(this.s, od3Var.s).a(this.x, od3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(od3Var.y), cn7Var).c(this.I, od3Var.I).c(this.F, od3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(od3Var.G), cn7Var).a(this.H, od3Var.H).c(z2, od3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(od3Var.M), cn7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), hx7Var.a());
        }
        zp2 b2 = b.c(this.N, od3Var.N).c(this.O, od3Var.O).c(this.P, od3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(od3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(od3Var.K), a);
        if (Objects.equals(this.h, od3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
