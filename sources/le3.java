// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class le3 extends se3 implements Comparable {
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
    public final pe3 n;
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
    public le3(int i, u4c u4cVar, int i2, pe3 pe3Var, int i3, boolean z, je3 je3Var, int i4) {
        super(i, u4cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        np4 np4Var;
        boolean z3;
        pe3 pe3Var2;
        boolean z4;
        b5c b5cVar;
        boolean z5;
        this.n = pe3Var;
        boolean z6 = pe3Var.z0;
        bc9 bc9Var = pe3Var.v;
        bc9 bc9Var2 = pe3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = ue3.h(this.d.d);
        this.r = ow6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = bc9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = ue3.g(this.d, (String) bc9Var2.get(i11), false);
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
        int i14 = pe3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = ue3.f(this.d, pe3Var.r);
        np4 np4Var2 = this.d;
        int i15 = np4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (np4Var2.e & 1) != 0;
        String str = np4Var2.t;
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
            int i16 = np4Var2.N;
            this.J = i16;
            this.K = np4Var2.P;
            int i17 = np4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= pe3Var.u) && (i16 == -1 || i16 <= pe3Var.t) && je3Var.apply(np4Var2);
            I = ifc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = ue3.g(this.d, I[i7], false);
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
                if (i9 < bc9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(bc9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            np4Var = this.d;
            z3 = this.f;
            pe3Var2 = this.n;
            z4 = pe3Var2.B0;
            b5cVar = pe3Var2.w;
            if (ow6.c(i3, z4) && ((z3 || pe3Var2.y0) && (b5cVar.a != 2 || ue3.j(pe3Var2, i3, np4Var)))) {
                b = (ow6.c(i3, false) || !z3 || np4Var.k == -1 || pe3Var2.G || pe3Var2.F || (!pe3Var2.C0 && z) || b5cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = np4Var2.N;
        this.J = i162;
        this.K = np4Var2.P;
        int i172 = np4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= pe3Var.u) && (i162 == -1 || i162 <= pe3Var.t) && je3Var.apply(np4Var2);
        I = ifc.I();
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
            if (i9 < bc9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        np4Var = this.d;
        z3 = this.f;
        pe3Var2 = this.n;
        z4 = pe3Var2.B0;
        b5cVar = pe3Var2.w;
        if (ow6.c(i3, z4)) {
            if (ow6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // se3
    public final int a() {
        return this.e;
    }

    @Override // se3
    public final boolean b(se3 se3Var) {
        int i;
        String str;
        le3 le3Var = (le3) se3Var;
        np4 np4Var = le3Var.d;
        this.n.getClass();
        np4 np4Var2 = this.d;
        int i2 = np4Var2.N;
        if (i2 == -1 || i2 != np4Var.N) {
            return false;
        }
        return (this.E || ((str = np4Var2.t) != null && TextUtils.equals(str, np4Var.t))) && (i = np4Var2.P) != -1 && i == np4Var.P && this.N == le3Var.N && this.O == le3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(le3 le3Var) {
        jw7 jw7Var;
        jw7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ue3.l;
            jw7Var = a;
        } else {
            jw7 jw7Var2 = ue3.l;
            jw7Var = jw7Var2;
            a = jw7Var2.a();
        }
        boolean z3 = le3Var.r;
        int i = le3Var.L;
        vq2 c = vq2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(le3Var.w);
        vm7 vm7Var = vm7.c;
        vq2 b = c.b(valueOf, valueOf2, vm7Var).a(this.s, le3Var.s).a(this.x, le3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(le3Var.y), vm7Var).c(this.I, le3Var.I).c(this.F, le3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(le3Var.G), vm7Var).a(this.H, le3Var.H).c(z2, le3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(le3Var.M), vm7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), jw7Var.a());
        }
        vq2 b2 = b.c(this.N, le3Var.N).c(this.O, le3Var.O).c(this.P, le3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(le3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(le3Var.K), a);
        if (Objects.equals(this.h, le3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
