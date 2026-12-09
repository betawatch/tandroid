// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mf3 extends tf3 implements Comparable {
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
    public final qf3 n;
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
    public mf3(int i, fac facVar, int i2, qf3 qf3Var, int i3, boolean z, lf3 lf3Var, int i4) {
        super(i, facVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        ur4 ur4Var;
        boolean z3;
        qf3 qf3Var2;
        boolean z4;
        mac macVar;
        boolean z5;
        this.n = qf3Var;
        boolean z6 = qf3Var.z0;
        mh9 mh9Var = qf3Var.v;
        mh9 mh9Var2 = qf3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = vf3.h(this.d.d);
        this.r = j07.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = mh9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = vf3.g(this.d, (String) mh9Var2.get(i11), false);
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
        int i14 = qf3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = vf3.f(this.d, qf3Var.r);
        ur4 ur4Var2 = this.d;
        int i15 = ur4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (ur4Var2.e & 1) != 0;
        String str = ur4Var2.t;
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
            int i16 = ur4Var2.N;
            this.J = i16;
            this.K = ur4Var2.P;
            int i17 = ur4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= qf3Var.u) && (i16 == -1 || i16 <= qf3Var.t) && lf3Var.apply(ur4Var2);
            I = wkc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = vf3.g(this.d, I[i7], false);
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
                if (i9 < mh9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(mh9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            ur4Var = this.d;
            z3 = this.f;
            qf3Var2 = this.n;
            z4 = qf3Var2.B0;
            macVar = qf3Var2.w;
            if (j07.c(i3, z4) && ((z3 || qf3Var2.y0) && (macVar.a != 2 || vf3.j(qf3Var2, i3, ur4Var)))) {
                b = (j07.c(i3, false) || !z3 || ur4Var.k == -1 || qf3Var2.G || qf3Var2.F || (!qf3Var2.C0 && z) || macVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = ur4Var2.N;
        this.J = i162;
        this.K = ur4Var2.P;
        int i172 = ur4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= qf3Var.u) && (i162 == -1 || i162 <= qf3Var.t) && lf3Var.apply(ur4Var2);
        I = wkc.I();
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
            if (i9 < mh9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        ur4Var = this.d;
        z3 = this.f;
        qf3Var2 = this.n;
        z4 = qf3Var2.B0;
        macVar = qf3Var2.w;
        if (j07.c(i3, z4)) {
            if (j07.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // tf3
    public final int a() {
        return this.e;
    }

    @Override // tf3
    public final boolean b(tf3 tf3Var) {
        int i;
        String str;
        mf3 mf3Var = (mf3) tf3Var;
        ur4 ur4Var = mf3Var.d;
        this.n.getClass();
        ur4 ur4Var2 = this.d;
        int i2 = ur4Var2.N;
        if (i2 == -1 || i2 != ur4Var.N) {
            return false;
        }
        return (this.E || ((str = ur4Var2.t) != null && TextUtils.equals(str, ur4Var.t))) && (i = ur4Var2.P) != -1 && i == ur4Var.P && this.N == mf3Var.N && this.O == mf3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(mf3 mf3Var) {
        w18 w18Var;
        w18 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = vf3.l;
            w18Var = a;
        } else {
            w18 w18Var2 = vf3.l;
            w18Var = w18Var2;
            a = w18Var2.a();
        }
        boolean z3 = mf3Var.r;
        int i = mf3Var.L;
        pr2 c = pr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(mf3Var.w);
        rq7 rq7Var = rq7.c;
        pr2 b = c.b(valueOf, valueOf2, rq7Var).a(this.s, mf3Var.s).a(this.x, mf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(mf3Var.y), rq7Var).c(this.I, mf3Var.I).c(this.F, mf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(mf3Var.G), rq7Var).a(this.H, mf3Var.H).c(z2, mf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(mf3Var.M), rq7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), w18Var.a());
        }
        pr2 b2 = b.c(this.N, mf3Var.N).c(this.O, mf3Var.O).c(this.P, mf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(mf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(mf3Var.K), a);
        if (Objects.equals(this.h, mf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
