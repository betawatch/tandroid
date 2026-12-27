// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class si3 extends zi3 implements Comparable {
    public final boolean H;
    public final boolean I;
    public final int J;
    public final int K;
    public final boolean L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final byte e;
    public final boolean f;
    public final String h;
    public final wi3 n;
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
    public si3(int i, v5e v5eVar, int i2, wi3 wi3Var, int i3, boolean z, qi3 qi3Var, int i4) {
        super(i, v5eVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        cx4 cx4Var;
        boolean z3;
        wi3 wi3Var2;
        boolean z4;
        c6e c6eVar;
        boolean z5;
        this.n = wi3Var;
        boolean z6 = wi3Var.z0;
        tq9 tq9Var = wi3Var.v;
        tq9 tq9Var2 = wi3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = bj3.h(this.d.d);
        this.r = de9.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = tq9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = bj3.g(this.d, (String) tq9Var2.get(i11), false);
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
        int i14 = wi3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = bj3.f(this.d, wi3Var.r);
        cx4 cx4Var2 = this.d;
        int i15 = cx4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (cx4Var2.e & 1) != 0;
        String str = cx4Var2.t;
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
            this.S = z2;
            int i16 = cx4Var2.N;
            this.M = i16;
            this.N = cx4Var2.P;
            int i17 = cx4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= wi3Var.u) && (i16 == -1 || i16 <= wi3Var.t) && qi3Var.apply(cx4Var2);
            K = ghe.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = bj3.g(this.d, K[i7], false);
                    if (i8 <= 0) {
                        i7++;
                    }
                } else {
                    i8 = 0;
                    i7 = Integer.MAX_VALUE;
                }
            }
            this.J = i7;
            this.K = i8;
            i9 = 0;
            while (true) {
                if (i9 < tq9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(tq9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            cx4Var = this.d;
            z3 = this.f;
            wi3Var2 = this.n;
            z4 = wi3Var2.B0;
            c6eVar = wi3Var2.w;
            if (de9.c(i3, z4) && ((z3 || wi3Var2.y0) && (c6eVar.a != 2 || bj3.j(wi3Var2, i3, cx4Var)))) {
                b = (de9.c(i3, false) || !z3 || cx4Var.k == -1 || wi3Var2.G || wi3Var2.F || (!wi3Var2.C0 && z) || c6eVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = cx4Var2.N;
        this.M = i162;
        this.N = cx4Var2.P;
        int i172 = cx4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= wi3Var.u) && (i162 == -1 || i162 <= wi3Var.t) && qi3Var.apply(cx4Var2);
        K = ghe.K();
        i7 = 0;
        while (true) {
            if (i7 >= K.length) {
            }
            i7++;
        }
        this.J = i7;
        this.K = i8;
        i9 = 0;
        while (true) {
            if (i9 < tq9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        cx4Var = this.d;
        z3 = this.f;
        wi3Var2 = this.n;
        z4 = wi3Var2.B0;
        c6eVar = wi3Var2.w;
        if (de9.c(i3, z4)) {
            if (de9.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // zi3
    public final int a() {
        return this.e;
    }

    @Override // zi3
    public final boolean b(zi3 zi3Var) {
        int i;
        String str;
        si3 si3Var = (si3) zi3Var;
        cx4 cx4Var = si3Var.d;
        this.n.getClass();
        cx4 cx4Var2 = this.d;
        int i2 = cx4Var2.N;
        if (i2 == -1 || i2 != cx4Var.N) {
            return false;
        }
        return (this.H || ((str = cx4Var2.t) != null && TextUtils.equals(str, cx4Var.t))) && (i = cx4Var2.P) != -1 && i == cx4Var.P && this.Q == si3Var.Q && this.R == si3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(si3 si3Var) {
        qa8 qa8Var;
        qa8 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = bj3.l;
            qa8Var = a;
        } else {
            qa8 qa8Var2 = bj3.l;
            qa8Var = qa8Var2;
            a = qa8Var2.a();
        }
        boolean z3 = si3Var.r;
        int i = si3Var.O;
        au2 d = au2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(si3Var.w);
        ry7 ry7Var = ry7.c;
        au2 c = d.c(valueOf, valueOf2, ry7Var).a(this.s, si3Var.s).a(this.x, si3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(si3Var.y), ry7Var).d(this.L, si3Var.L).d(this.I, si3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(si3Var.J), ry7Var).a(this.K, si3Var.K).d(z2, si3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(si3Var.P), ry7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), qa8Var.a());
        }
        au2 c2 = c.d(this.Q, si3Var.Q).d(this.R, si3Var.R).d(this.S, si3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(si3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(si3Var.N), a);
        if (Objects.equals(this.h, si3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
