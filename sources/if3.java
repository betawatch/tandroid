// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class if3 extends pf3 implements Comparable {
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
    public final mf3 n;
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
    public if3(int i, l9c l9cVar, int i2, mf3 mf3Var, int i3, boolean z, gf3 gf3Var, int i4) {
        super(i, l9cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        or4 or4Var;
        boolean z3;
        mf3 mf3Var2;
        boolean z4;
        s9c s9cVar;
        boolean z5;
        this.n = mf3Var;
        boolean z6 = mf3Var.z0;
        ig9 ig9Var = mf3Var.v;
        ig9 ig9Var2 = mf3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = rf3.h(this.d.d);
        this.r = ez6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = ig9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = rf3.g(this.d, (String) ig9Var2.get(i11), false);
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
        int i14 = mf3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = rf3.f(this.d, mf3Var.r);
        or4 or4Var2 = this.d;
        int i15 = or4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (or4Var2.e & 1) != 0;
        String str = or4Var2.t;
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
            int i16 = or4Var2.N;
            this.J = i16;
            this.K = or4Var2.P;
            int i17 = or4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= mf3Var.u) && (i16 == -1 || i16 <= mf3Var.t) && gf3Var.apply(or4Var2);
            I = dkc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = rf3.g(this.d, I[i7], false);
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
                if (i9 < ig9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(ig9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            or4Var = this.d;
            z3 = this.f;
            mf3Var2 = this.n;
            z4 = mf3Var2.B0;
            s9cVar = mf3Var2.w;
            if (ez6.c(i3, z4) && ((z3 || mf3Var2.y0) && (s9cVar.a != 2 || rf3.j(mf3Var2, i3, or4Var)))) {
                b = (ez6.c(i3, false) || !z3 || or4Var.k == -1 || mf3Var2.G || mf3Var2.F || (!mf3Var2.C0 && z) || s9cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = or4Var2.N;
        this.J = i162;
        this.K = or4Var2.P;
        int i172 = or4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= mf3Var.u) && (i162 == -1 || i162 <= mf3Var.t) && gf3Var.apply(or4Var2);
        I = dkc.I();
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
            if (i9 < ig9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        or4Var = this.d;
        z3 = this.f;
        mf3Var2 = this.n;
        z4 = mf3Var2.B0;
        s9cVar = mf3Var2.w;
        if (ez6.c(i3, z4)) {
            if (ez6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // pf3
    public final int a() {
        return this.e;
    }

    @Override // pf3
    public final boolean b(pf3 pf3Var) {
        int i;
        String str;
        if3 if3Var = (if3) pf3Var;
        or4 or4Var = if3Var.d;
        this.n.getClass();
        or4 or4Var2 = this.d;
        int i2 = or4Var2.N;
        if (i2 == -1 || i2 != or4Var.N) {
            return false;
        }
        return (this.E || ((str = or4Var2.t) != null && TextUtils.equals(str, or4Var.t))) && (i = or4Var2.P) != -1 && i == or4Var.P && this.N == if3Var.N && this.O == if3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(if3 if3Var) {
        r08 r08Var;
        r08 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = rf3.l;
            r08Var = a;
        } else {
            r08 r08Var2 = rf3.l;
            r08Var = r08Var2;
            a = r08Var2.a();
        }
        boolean z3 = if3Var.r;
        int i = if3Var.L;
        kr2 c = kr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(if3Var.w);
        jp7 jp7Var = jp7.c;
        kr2 b = c.b(valueOf, valueOf2, jp7Var).a(this.s, if3Var.s).a(this.x, if3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(if3Var.y), jp7Var).c(this.I, if3Var.I).c(this.F, if3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(if3Var.G), jp7Var).a(this.H, if3Var.H).c(z2, if3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(if3Var.M), jp7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), r08Var.a());
        }
        kr2 b2 = b.c(this.N, if3Var.N).c(this.O, if3Var.O).c(this.P, if3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(if3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(if3Var.K), a);
        if (Objects.equals(this.h, if3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
