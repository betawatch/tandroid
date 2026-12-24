// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bj3 extends ij3 implements Comparable {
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
    public final fj3 n;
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
    public bj3(int i, rmc rmcVar, int i2, fj3 fj3Var, int i3, boolean z, zi3 zi3Var, int i4) {
        super(i, rmcVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        ix4 ix4Var;
        boolean z3;
        fj3 fj3Var2;
        boolean z4;
        ymc ymcVar;
        boolean z5;
        this.n = fj3Var;
        boolean z6 = fj3Var.z0;
        zq9 zq9Var = fj3Var.v;
        zq9 zq9Var2 = fj3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = kj3.h(this.d.d);
        this.r = dg9.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = zq9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = kj3.g(this.d, (String) zq9Var2.get(i11), false);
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
        int i14 = fj3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = kj3.f(this.d, fj3Var.r);
        ix4 ix4Var2 = this.d;
        int i15 = ix4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (ix4Var2.e & 1) != 0;
        String str = ix4Var2.t;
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
            int i16 = ix4Var2.N;
            this.M = i16;
            this.N = ix4Var2.P;
            int i17 = ix4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= fj3Var.u) && (i16 == -1 || i16 <= fj3Var.t) && zi3Var.apply(ix4Var2);
            K = ayc.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = kj3.g(this.d, K[i7], false);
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
                if (i9 < zq9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(zq9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            ix4Var = this.d;
            z3 = this.f;
            fj3Var2 = this.n;
            z4 = fj3Var2.B0;
            ymcVar = fj3Var2.w;
            if (dg9.c(i3, z4) && ((z3 || fj3Var2.y0) && (ymcVar.a != 2 || kj3.j(fj3Var2, i3, ix4Var)))) {
                b = (dg9.c(i3, false) || !z3 || ix4Var.k == -1 || fj3Var2.G || fj3Var2.F || (!fj3Var2.C0 && z) || ymcVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = ix4Var2.N;
        this.M = i162;
        this.N = ix4Var2.P;
        int i172 = ix4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= fj3Var.u) && (i162 == -1 || i162 <= fj3Var.t) && zi3Var.apply(ix4Var2);
        K = ayc.K();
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
            if (i9 < zq9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        ix4Var = this.d;
        z3 = this.f;
        fj3Var2 = this.n;
        z4 = fj3Var2.B0;
        ymcVar = fj3Var2.w;
        if (dg9.c(i3, z4)) {
            if (dg9.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // ij3
    public final int a() {
        return this.e;
    }

    @Override // ij3
    public final boolean b(ij3 ij3Var) {
        int i;
        String str;
        bj3 bj3Var = (bj3) ij3Var;
        ix4 ix4Var = bj3Var.d;
        this.n.getClass();
        ix4 ix4Var2 = this.d;
        int i2 = ix4Var2.N;
        if (i2 == -1 || i2 != ix4Var.N) {
            return false;
        }
        return (this.H || ((str = ix4Var2.t) != null && TextUtils.equals(str, ix4Var.t))) && (i = ix4Var2.P) != -1 && i == ix4Var.P && this.Q == bj3Var.Q && this.R == bj3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(bj3 bj3Var) {
        ua8 ua8Var;
        ua8 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = kj3.l;
            ua8Var = a;
        } else {
            ua8 ua8Var2 = kj3.l;
            ua8Var = ua8Var2;
            a = ua8Var2.a();
        }
        boolean z3 = bj3Var.r;
        int i = bj3Var.O;
        iu2 d = iu2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(bj3Var.w);
        uy7 uy7Var = uy7.c;
        iu2 c = d.c(valueOf, valueOf2, uy7Var).a(this.s, bj3Var.s).a(this.x, bj3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(bj3Var.y), uy7Var).d(this.L, bj3Var.L).d(this.I, bj3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(bj3Var.J), uy7Var).a(this.K, bj3Var.K).d(z2, bj3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(bj3Var.P), uy7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), ua8Var.a());
        }
        iu2 c2 = c.d(this.Q, bj3Var.Q).d(this.R, bj3Var.R).d(this.S, bj3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(bj3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(bj3Var.N), a);
        if (Objects.equals(this.h, bj3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
