// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class he3 extends oe3 implements Comparable {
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
    public final le3 n;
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
    public he3(int i, i8f i8fVar, int i2, le3 le3Var, int i3, boolean z, fe3 fe3Var, int i4) {
        super(i, i8fVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        qq4 qq4Var;
        boolean z3;
        le3 le3Var2;
        boolean z4;
        p8f p8fVar;
        boolean z5;
        this.n = le3Var;
        boolean z6 = le3Var.z0;
        wd9 wd9Var = le3Var.v;
        wd9 wd9Var2 = le3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = qe3.h(this.d.d);
        this.r = dd8.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = wd9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = qe3.g(this.d, (String) wd9Var2.get(i11), false);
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
        int i14 = le3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = qe3.f(this.d, le3Var.r);
        qq4 qq4Var2 = this.d;
        int i15 = qq4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (qq4Var2.e & 1) != 0;
        String str = qq4Var2.t;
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
            int i16 = qq4Var2.N;
            this.M = i16;
            this.N = qq4Var2.P;
            int i17 = qq4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= le3Var.u) && (i16 == -1 || i16 <= le3Var.t) && fe3Var.apply(qq4Var2);
            K = pjf.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = qe3.g(this.d, K[i7], false);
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
                if (i9 < wd9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(wd9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            qq4Var = this.d;
            z3 = this.f;
            le3Var2 = this.n;
            z4 = le3Var2.B0;
            p8fVar = le3Var2.w;
            if (dd8.c(i3, z4) && ((z3 || le3Var2.y0) && (p8fVar.a != 2 || qe3.j(le3Var2, i3, qq4Var)))) {
                b = (dd8.c(i3, false) || !z3 || qq4Var.k == -1 || le3Var2.G || le3Var2.F || (!le3Var2.C0 && z) || p8fVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = qq4Var2.N;
        this.M = i162;
        this.N = qq4Var2.P;
        int i172 = qq4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= le3Var.u) && (i162 == -1 || i162 <= le3Var.t) && fe3Var.apply(qq4Var2);
        K = pjf.K();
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
            if (i9 < wd9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        qq4Var = this.d;
        z3 = this.f;
        le3Var2 = this.n;
        z4 = le3Var2.B0;
        p8fVar = le3Var2.w;
        if (dd8.c(i3, z4)) {
            if (dd8.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // oe3
    public final int a() {
        return this.e;
    }

    @Override // oe3
    public final boolean b(oe3 oe3Var) {
        int i;
        String str;
        he3 he3Var = (he3) oe3Var;
        qq4 qq4Var = he3Var.d;
        this.n.getClass();
        qq4 qq4Var2 = this.d;
        int i2 = qq4Var2.N;
        if (i2 == -1 || i2 != qq4Var.N) {
            return false;
        }
        return (this.H || ((str = qq4Var2.t) != null && TextUtils.equals(str, qq4Var.t))) && (i = qq4Var2.P) != -1 && i == qq4Var.P && this.Q == he3Var.Q && this.R == he3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(he3 he3Var) {
        g08 g08Var;
        g08 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = qe3.l;
            g08Var = a;
        } else {
            g08 g08Var2 = qe3.l;
            g08Var = g08Var2;
            a = g08Var2.a();
        }
        boolean z3 = he3Var.r;
        int i = he3Var.O;
        wp2 d = wp2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(he3Var.w);
        ko7 ko7Var = ko7.c;
        wp2 c = d.c(valueOf, valueOf2, ko7Var).a(this.s, he3Var.s).a(this.x, he3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(he3Var.y), ko7Var).d(this.L, he3Var.L).d(this.I, he3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(he3Var.J), ko7Var).a(this.K, he3Var.K).d(z2, he3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(he3Var.P), ko7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), g08Var.a());
        }
        wp2 c2 = c.d(this.Q, he3Var.Q).d(this.R, he3Var.R).d(this.S, he3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(he3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(he3Var.N), a);
        if (Objects.equals(this.h, he3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
