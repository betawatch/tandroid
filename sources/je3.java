// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class je3 extends qe3 implements Comparable {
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
    public final ne3 n;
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
    public je3(int i, y6c y6cVar, int i2, ne3 ne3Var, int i3, boolean z, he3 he3Var, int i4) {
        super(i, y6cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        jq4 jq4Var;
        boolean z3;
        ne3 ne3Var2;
        boolean z4;
        f7c f7cVar;
        boolean z5;
        this.n = ne3Var;
        boolean z6 = ne3Var.z0;
        de9 de9Var = ne3Var.v;
        de9 de9Var2 = ne3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = se3.h(this.d.d);
        this.r = rw6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = de9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = se3.g(this.d, (String) de9Var2.get(i11), false);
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
        int i14 = ne3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = se3.f(this.d, ne3Var.r);
        jq4 jq4Var2 = this.d;
        int i15 = jq4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (jq4Var2.e & 1) != 0;
        String str = jq4Var2.t;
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
            int i16 = jq4Var2.N;
            this.J = i16;
            this.K = jq4Var2.P;
            int i17 = jq4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= ne3Var.u) && (i16 == -1 || i16 <= ne3Var.t) && he3Var.apply(jq4Var2);
            I = mhc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = se3.g(this.d, I[i7], false);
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
                if (i9 < de9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(de9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            jq4Var = this.d;
            z3 = this.f;
            ne3Var2 = this.n;
            z4 = ne3Var2.B0;
            f7cVar = ne3Var2.w;
            if (rw6.c(i3, z4) && ((z3 || ne3Var2.y0) && (f7cVar.a != 2 || se3.j(ne3Var2, i3, jq4Var)))) {
                b = (rw6.c(i3, false) || !z3 || jq4Var.k == -1 || ne3Var2.G || ne3Var2.F || (!ne3Var2.C0 && z) || f7cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = jq4Var2.N;
        this.J = i162;
        this.K = jq4Var2.P;
        int i172 = jq4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= ne3Var.u) && (i162 == -1 || i162 <= ne3Var.t) && he3Var.apply(jq4Var2);
        I = mhc.I();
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
            if (i9 < de9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        jq4Var = this.d;
        z3 = this.f;
        ne3Var2 = this.n;
        z4 = ne3Var2.B0;
        f7cVar = ne3Var2.w;
        if (rw6.c(i3, z4)) {
            if (rw6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // qe3
    public final int a() {
        return this.e;
    }

    @Override // qe3
    public final boolean b(qe3 qe3Var) {
        int i;
        String str;
        je3 je3Var = (je3) qe3Var;
        jq4 jq4Var = je3Var.d;
        this.n.getClass();
        jq4 jq4Var2 = this.d;
        int i2 = jq4Var2.N;
        if (i2 == -1 || i2 != jq4Var.N) {
            return false;
        }
        return (this.E || ((str = jq4Var2.t) != null && TextUtils.equals(str, jq4Var.t))) && (i = jq4Var2.P) != -1 && i == jq4Var.P && this.N == je3Var.N && this.O == je3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(je3 je3Var) {
        my7 my7Var;
        my7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = se3.l;
            my7Var = a;
        } else {
            my7 my7Var2 = se3.l;
            my7Var = my7Var2;
            a = my7Var2.a();
        }
        boolean z3 = je3Var.r;
        int i = je3Var.L;
        sq2 c = sq2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(je3Var.w);
        co7 co7Var = co7.c;
        sq2 b = c.b(valueOf, valueOf2, co7Var).a(this.s, je3Var.s).a(this.x, je3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(je3Var.y), co7Var).c(this.I, je3Var.I).c(this.F, je3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(je3Var.G), co7Var).a(this.H, je3Var.H).c(z2, je3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(je3Var.M), co7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), my7Var.a());
        }
        sq2 b2 = b.c(this.N, je3Var.N).c(this.O, je3Var.O).c(this.P, je3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(je3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(je3Var.K), a);
        if (Objects.equals(this.h, je3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
