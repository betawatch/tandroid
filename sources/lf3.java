// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lf3 extends sf3 implements Comparable {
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
    public final pf3 n;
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
    public lf3(int i, z9c z9cVar, int i2, pf3 pf3Var, int i3, boolean z, jf3 jf3Var, int i4) {
        super(i, z9cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        sr4 sr4Var;
        boolean z3;
        pf3 pf3Var2;
        boolean z4;
        gac gacVar;
        boolean z5;
        this.n = pf3Var;
        boolean z6 = pf3Var.z0;
        dh9 dh9Var = pf3Var.v;
        dh9 dh9Var2 = pf3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = uf3.h(this.d.d);
        this.r = xz6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = dh9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = uf3.g(this.d, (String) dh9Var2.get(i11), false);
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
        int i14 = pf3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = uf3.f(this.d, pf3Var.r);
        sr4 sr4Var2 = this.d;
        int i15 = sr4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (sr4Var2.e & 1) != 0;
        String str = sr4Var2.t;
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
            int i16 = sr4Var2.N;
            this.J = i16;
            this.K = sr4Var2.P;
            int i17 = sr4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= pf3Var.u) && (i16 == -1 || i16 <= pf3Var.t) && jf3Var.apply(sr4Var2);
            I = nkc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = uf3.g(this.d, I[i7], false);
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
                if (i9 < dh9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(dh9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            sr4Var = this.d;
            z3 = this.f;
            pf3Var2 = this.n;
            z4 = pf3Var2.B0;
            gacVar = pf3Var2.w;
            if (xz6.c(i3, z4) && ((z3 || pf3Var2.y0) && (gacVar.a != 2 || uf3.j(pf3Var2, i3, sr4Var)))) {
                b = (xz6.c(i3, false) || !z3 || sr4Var.k == -1 || pf3Var2.G || pf3Var2.F || (!pf3Var2.C0 && z) || gacVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = sr4Var2.N;
        this.J = i162;
        this.K = sr4Var2.P;
        int i172 = sr4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= pf3Var.u) && (i162 == -1 || i162 <= pf3Var.t) && jf3Var.apply(sr4Var2);
        I = nkc.I();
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
            if (i9 < dh9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        sr4Var = this.d;
        z3 = this.f;
        pf3Var2 = this.n;
        z4 = pf3Var2.B0;
        gacVar = pf3Var2.w;
        if (xz6.c(i3, z4)) {
            if (xz6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // sf3
    public final int a() {
        return this.e;
    }

    @Override // sf3
    public final boolean b(sf3 sf3Var) {
        int i;
        String str;
        lf3 lf3Var = (lf3) sf3Var;
        sr4 sr4Var = lf3Var.d;
        this.n.getClass();
        sr4 sr4Var2 = this.d;
        int i2 = sr4Var2.N;
        if (i2 == -1 || i2 != sr4Var.N) {
            return false;
        }
        return (this.E || ((str = sr4Var2.t) != null && TextUtils.equals(str, sr4Var.t))) && (i = sr4Var2.P) != -1 && i == sr4Var.P && this.N == lf3Var.N && this.O == lf3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(lf3 lf3Var) {
        l18 l18Var;
        l18 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = uf3.l;
            l18Var = a;
        } else {
            l18 l18Var2 = uf3.l;
            l18Var = l18Var2;
            a = l18Var2.a();
        }
        boolean z3 = lf3Var.r;
        int i = lf3Var.L;
        or2 c = or2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(lf3Var.w);
        eq7 eq7Var = eq7.c;
        or2 b = c.b(valueOf, valueOf2, eq7Var).a(this.s, lf3Var.s).a(this.x, lf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(lf3Var.y), eq7Var).c(this.I, lf3Var.I).c(this.F, lf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(lf3Var.G), eq7Var).a(this.H, lf3Var.H).c(z2, lf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(lf3Var.M), eq7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), l18Var.a());
        }
        or2 b2 = b.c(this.N, lf3Var.N).c(this.O, lf3Var.O).c(this.P, lf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(lf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(lf3Var.K), a);
        if (Objects.equals(this.h, lf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
