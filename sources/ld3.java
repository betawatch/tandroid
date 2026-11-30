// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ld3 extends sd3 implements Comparable {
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
    public final pd3 n;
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
    public ld3(int i, k4c k4cVar, int i2, pd3 pd3Var, int i3, boolean z, kd3 kd3Var, int i4) {
        super(i, k4cVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        ip4 ip4Var;
        boolean z3;
        pd3 pd3Var2;
        boolean z4;
        r4c r4cVar;
        boolean z5;
        this.n = pd3Var;
        boolean z6 = pd3Var.z0;
        rb9 rb9Var = pd3Var.v;
        rb9 rb9Var2 = pd3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = ud3.h(this.d.d);
        this.r = uv6.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = rb9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = ud3.g(this.d, (String) rb9Var2.get(i11), false);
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
        int i14 = pd3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = ud3.f(this.d, pd3Var.r);
        ip4 ip4Var2 = this.d;
        int i15 = ip4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (ip4Var2.e & 1) != 0;
        String str = ip4Var2.t;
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
            int i16 = ip4Var2.N;
            this.J = i16;
            this.K = ip4Var2.P;
            int i17 = ip4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= pd3Var.u) && (i16 == -1 || i16 <= pd3Var.t) && kd3Var.apply(ip4Var2);
            I = xec.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = ud3.g(this.d, I[i7], false);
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
                if (i9 < rb9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(rb9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            ip4Var = this.d;
            z3 = this.f;
            pd3Var2 = this.n;
            z4 = pd3Var2.B0;
            r4cVar = pd3Var2.w;
            if (uv6.c(i3, z4) && ((z3 || pd3Var2.y0) && (r4cVar.a != 2 || ud3.j(pd3Var2, i3, ip4Var)))) {
                b = (uv6.c(i3, false) || !z3 || ip4Var.k == -1 || pd3Var2.G || pd3Var2.F || (!pd3Var2.C0 && z) || r4cVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = ip4Var2.N;
        this.J = i162;
        this.K = ip4Var2.P;
        int i172 = ip4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= pd3Var.u) && (i162 == -1 || i162 <= pd3Var.t) && kd3Var.apply(ip4Var2);
        I = xec.I();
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
            if (i9 < rb9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        ip4Var = this.d;
        z3 = this.f;
        pd3Var2 = this.n;
        z4 = pd3Var2.B0;
        r4cVar = pd3Var2.w;
        if (uv6.c(i3, z4)) {
            if (uv6.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // sd3
    public final int a() {
        return this.e;
    }

    @Override // sd3
    public final boolean b(sd3 sd3Var) {
        int i;
        String str;
        ld3 ld3Var = (ld3) sd3Var;
        ip4 ip4Var = ld3Var.d;
        this.n.getClass();
        ip4 ip4Var2 = this.d;
        int i2 = ip4Var2.N;
        if (i2 == -1 || i2 != ip4Var.N) {
            return false;
        }
        return (this.E || ((str = ip4Var2.t) != null && TextUtils.equals(str, ip4Var.t))) && (i = ip4Var2.P) != -1 && i == ip4Var.P && this.N == ld3Var.N && this.O == ld3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ld3 ld3Var) {
        aw7 aw7Var;
        aw7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ud3.l;
            aw7Var = a;
        } else {
            aw7 aw7Var2 = ud3.l;
            aw7Var = aw7Var2;
            a = aw7Var2.a();
        }
        boolean z3 = ld3Var.r;
        int i = ld3Var.L;
        yp2 c = yp2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(ld3Var.w);
        am7 am7Var = am7.c;
        yp2 b = c.b(valueOf, valueOf2, am7Var).a(this.s, ld3Var.s).a(this.x, ld3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(ld3Var.y), am7Var).c(this.I, ld3Var.I).c(this.F, ld3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(ld3Var.G), am7Var).a(this.H, ld3Var.H).c(z2, ld3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(ld3Var.M), am7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), aw7Var.a());
        }
        yp2 b2 = b.c(this.N, ld3Var.N).c(this.O, ld3Var.O).c(this.P, ld3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(ld3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(ld3Var.K), a);
        if (Objects.equals(this.h, ld3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
