// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cf3 extends jf3 implements Comparable {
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
    public final gf3 n;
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
    public cf3(int i, q7c q7cVar, int i2, gf3 gf3Var, int i3, boolean z, af3 af3Var, int i4) {
        super(i, q7cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        cr4 cr4Var;
        boolean z3;
        gf3 gf3Var2;
        boolean z4;
        x7c x7cVar;
        boolean z5;
        this.n = gf3Var;
        boolean z6 = gf3Var.z0;
        se9 se9Var = gf3Var.v;
        se9 se9Var2 = gf3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = lf3.h(this.d.d);
        this.r = my6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = se9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = lf3.g(this.d, (String) se9Var2.get(i11), false);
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
        int i14 = gf3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = lf3.f(this.d, gf3Var.r);
        cr4 cr4Var2 = this.d;
        int i15 = cr4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (cr4Var2.e & 1) != 0;
        String str = cr4Var2.t;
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
            int i16 = cr4Var2.N;
            this.J = i16;
            this.K = cr4Var2.P;
            int i17 = cr4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= gf3Var.u) && (i16 == -1 || i16 <= gf3Var.t) && af3Var.apply(cr4Var2);
            I = gic.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = lf3.g(this.d, I[i7], false);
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
                if (i9 < se9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(se9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            cr4Var = this.d;
            z3 = this.f;
            gf3Var2 = this.n;
            z4 = gf3Var2.B0;
            x7cVar = gf3Var2.w;
            if (my6.c(i3, z4) && ((z3 || gf3Var2.y0) && (x7cVar.a != 2 || lf3.j(gf3Var2, i3, cr4Var)))) {
                b = (my6.c(i3, false) || !z3 || cr4Var.k == -1 || gf3Var2.G || gf3Var2.F || (!gf3Var2.C0 && z) || x7cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = cr4Var2.N;
        this.J = i162;
        this.K = cr4Var2.P;
        int i172 = cr4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= gf3Var.u) && (i162 == -1 || i162 <= gf3Var.t) && af3Var.apply(cr4Var2);
        I = gic.I();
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
            if (i9 < se9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        cr4Var = this.d;
        z3 = this.f;
        gf3Var2 = this.n;
        z4 = gf3Var2.B0;
        x7cVar = gf3Var2.w;
        if (my6.c(i3, z4)) {
            if (my6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // jf3
    public final int a() {
        return this.e;
    }

    @Override // jf3
    public final boolean b(jf3 jf3Var) {
        int i;
        String str;
        cf3 cf3Var = (cf3) jf3Var;
        cr4 cr4Var = cf3Var.d;
        this.n.getClass();
        cr4 cr4Var2 = this.d;
        int i2 = cr4Var2.N;
        if (i2 == -1 || i2 != cr4Var.N) {
            return false;
        }
        return (this.E || ((str = cr4Var2.t) != null && TextUtils.equals(str, cr4Var.t))) && (i = cr4Var2.P) != -1 && i == cr4Var.P && this.N == cf3Var.N && this.O == cf3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(cf3 cf3Var) {
        bz7 bz7Var;
        bz7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = lf3.l;
            bz7Var = a;
        } else {
            bz7 bz7Var2 = lf3.l;
            bz7Var = bz7Var2;
            a = bz7Var2.a();
        }
        boolean z3 = cf3Var.r;
        int i = cf3Var.L;
        fr2 c = fr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(cf3Var.w);
        ro7 ro7Var = ro7.c;
        fr2 b = c.b(valueOf, valueOf2, ro7Var).a(this.s, cf3Var.s).a(this.x, cf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(cf3Var.y), ro7Var).c(this.I, cf3Var.I).c(this.F, cf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(cf3Var.G), ro7Var).a(this.H, cf3Var.H).c(z2, cf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(cf3Var.M), ro7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), bz7Var.a());
        }
        fr2 b2 = b.c(this.N, cf3Var.N).c(this.O, cf3Var.O).c(this.P, cf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(cf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(cf3Var.K), a);
        if (Objects.equals(this.h, cf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
