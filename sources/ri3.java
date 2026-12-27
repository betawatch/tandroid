// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ri3 extends yi3 implements Comparable {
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
    public final vi3 n;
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
    public ri3(int i, i4e i4eVar, int i2, vi3 vi3Var, int i3, boolean z, pi3 pi3Var, int i4) {
        super(i, i4eVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        bx4 bx4Var;
        boolean z3;
        vi3 vi3Var2;
        boolean z4;
        p4e p4eVar;
        boolean z5;
        this.n = vi3Var;
        boolean z6 = vi3Var.z0;
        up9 up9Var = vi3Var.v;
        up9 up9Var2 = vi3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = aj3.h(this.d.d);
        this.r = dd9.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = up9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = aj3.g(this.d, (String) up9Var2.get(i11), false);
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
        int i14 = vi3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = aj3.f(this.d, vi3Var.r);
        bx4 bx4Var2 = this.d;
        int i15 = bx4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (bx4Var2.e & 1) != 0;
        String str = bx4Var2.t;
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
            int i16 = bx4Var2.N;
            this.M = i16;
            this.N = bx4Var2.P;
            int i17 = bx4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= vi3Var.u) && (i16 == -1 || i16 <= vi3Var.t) && pi3Var.apply(bx4Var2);
            K = ufe.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = aj3.g(this.d, K[i7], false);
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
                if (i9 < up9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(up9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            bx4Var = this.d;
            z3 = this.f;
            vi3Var2 = this.n;
            z4 = vi3Var2.B0;
            p4eVar = vi3Var2.w;
            if (dd9.c(i3, z4) && ((z3 || vi3Var2.y0) && (p4eVar.a != 2 || aj3.j(vi3Var2, i3, bx4Var)))) {
                b = (dd9.c(i3, false) || !z3 || bx4Var.k == -1 || vi3Var2.G || vi3Var2.F || (!vi3Var2.C0 && z) || p4eVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = bx4Var2.N;
        this.M = i162;
        this.N = bx4Var2.P;
        int i172 = bx4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= vi3Var.u) && (i162 == -1 || i162 <= vi3Var.t) && pi3Var.apply(bx4Var2);
        K = ufe.K();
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
            if (i9 < up9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        bx4Var = this.d;
        z3 = this.f;
        vi3Var2 = this.n;
        z4 = vi3Var2.B0;
        p4eVar = vi3Var2.w;
        if (dd9.c(i3, z4)) {
            if (dd9.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // yi3
    public final int a() {
        return this.e;
    }

    @Override // yi3
    public final boolean b(yi3 yi3Var) {
        int i;
        String str;
        ri3 ri3Var = (ri3) yi3Var;
        bx4 bx4Var = ri3Var.d;
        this.n.getClass();
        bx4 bx4Var2 = this.d;
        int i2 = bx4Var2.N;
        if (i2 == -1 || i2 != bx4Var.N) {
            return false;
        }
        return (this.H || ((str = bx4Var2.t) != null && TextUtils.equals(str, bx4Var.t))) && (i = bx4Var2.P) != -1 && i == bx4Var.P && this.Q == ri3Var.Q && this.R == ri3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ri3 ri3Var) {
        s98 s98Var;
        s98 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = aj3.l;
            s98Var = a;
        } else {
            s98 s98Var2 = aj3.l;
            s98Var = s98Var2;
            a = s98Var2.a();
        }
        boolean z3 = ri3Var.r;
        int i = ri3Var.O;
        zt2 d = zt2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(ri3Var.w);
        dy7 dy7Var = dy7.c;
        zt2 c = d.c(valueOf, valueOf2, dy7Var).a(this.s, ri3Var.s).a(this.x, ri3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(ri3Var.y), dy7Var).d(this.L, ri3Var.L).d(this.I, ri3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(ri3Var.J), dy7Var).a(this.K, ri3Var.K).d(z2, ri3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(ri3Var.P), dy7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), s98Var.a());
        }
        zt2 c2 = c.d(this.Q, ri3Var.Q).d(this.R, ri3Var.R).d(this.S, ri3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(ri3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(ri3Var.N), a);
        if (Objects.equals(this.h, ri3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
