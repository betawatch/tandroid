// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dd3 extends kd3 implements Comparable {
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
    public final hd3 n;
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
    public dd3(int i, l8f l8fVar, int i2, hd3 hd3Var, int i3, boolean z, bd3 bd3Var, int i4) {
        super(i, l8fVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        wo4 wo4Var;
        boolean z3;
        hd3 hd3Var2;
        boolean z4;
        s8f s8fVar;
        boolean z5;
        this.n = hd3Var;
        boolean z6 = hd3Var.z0;
        da9 da9Var = hd3Var.v;
        da9 da9Var2 = hd3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = md3.h(this.d.d);
        this.r = s98.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = da9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = md3.g(this.d, (String) da9Var2.get(i11), false);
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
        int i14 = hd3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = md3.f(this.d, hd3Var.r);
        wo4 wo4Var2 = this.d;
        int i15 = wo4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (wo4Var2.e & 1) != 0;
        String str = wo4Var2.t;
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
            int i16 = wo4Var2.N;
            this.M = i16;
            this.N = wo4Var2.P;
            int i17 = wo4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= hd3Var.u) && (i16 == -1 || i16 <= hd3Var.t) && bd3Var.apply(wo4Var2);
            K = ojf.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = md3.g(this.d, K[i7], false);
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
                if (i9 < da9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(da9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            wo4Var = this.d;
            z3 = this.f;
            hd3Var2 = this.n;
            z4 = hd3Var2.B0;
            s8fVar = hd3Var2.w;
            if (s98.c(i3, z4) && ((z3 || hd3Var2.y0) && (s8fVar.a != 2 || md3.j(hd3Var2, i3, wo4Var)))) {
                b = (s98.c(i3, false) || !z3 || wo4Var.k == -1 || hd3Var2.G || hd3Var2.F || (!hd3Var2.C0 && z) || s8fVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = wo4Var2.N;
        this.M = i162;
        this.N = wo4Var2.P;
        int i172 = wo4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= hd3Var.u) && (i162 == -1 || i162 <= hd3Var.t) && bd3Var.apply(wo4Var2);
        K = ojf.K();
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
            if (i9 < da9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        wo4Var = this.d;
        z3 = this.f;
        hd3Var2 = this.n;
        z4 = hd3Var2.B0;
        s8fVar = hd3Var2.w;
        if (s98.c(i3, z4)) {
            if (s98.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // kd3
    public final int a() {
        return this.e;
    }

    @Override // kd3
    public final boolean b(kd3 kd3Var) {
        int i;
        String str;
        dd3 dd3Var = (dd3) kd3Var;
        wo4 wo4Var = dd3Var.d;
        this.n.getClass();
        wo4 wo4Var2 = this.d;
        int i2 = wo4Var2.N;
        if (i2 == -1 || i2 != wo4Var.N) {
            return false;
        }
        return (this.H || ((str = wo4Var2.t) != null && TextUtils.equals(str, wo4Var.t))) && (i = wo4Var2.P) != -1 && i == wo4Var.P && this.Q == dd3Var.Q && this.R == dd3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(dd3 dd3Var) {
        qx7 qx7Var;
        qx7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = md3.l;
            qx7Var = a;
        } else {
            qx7 qx7Var2 = md3.l;
            qx7Var = qx7Var2;
            a = qx7Var2.a();
        }
        boolean z3 = dd3Var.r;
        int i = dd3Var.O;
        ap2 d = ap2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(dd3Var.w);
        wl7 wl7Var = wl7.c;
        ap2 c = d.c(valueOf, valueOf2, wl7Var).a(this.s, dd3Var.s).a(this.x, dd3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(dd3Var.y), wl7Var).d(this.L, dd3Var.L).d(this.I, dd3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(dd3Var.J), wl7Var).a(this.K, dd3Var.K).d(z2, dd3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(dd3Var.P), wl7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), qx7Var.a());
        }
        ap2 c2 = c.d(this.Q, dd3Var.Q).d(this.R, dd3Var.R).d(this.S, dd3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(dd3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(dd3Var.N), a);
        if (Objects.equals(this.h, dd3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
