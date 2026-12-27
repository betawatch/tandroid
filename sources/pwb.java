// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pwb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ ic0 i;

    public pwb(ic0 ic0Var, int i) {
        this.i = ic0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        ic0 ic0Var = this.i;
        tzb tzbVar = (tzb) ic0Var.f;
        sd4 sd4Var = (sd4) ic0Var.a;
        if (sd4Var.h() != 2 || !sd4Var.s() || sd4Var.v0() != 0) {
            if (this.g) {
                tzbVar.i(1);
            }
            this.g = false;
            return;
        }
        nud y0 = sd4Var.y0();
        Object l = y0.p() ? null : y0.l(sd4Var.A());
        int k0 = sd4Var.k0();
        int L = sd4Var.L();
        long b0 = sd4Var.b0();
        long max = Math.max(0L, sd4Var.o() - Math.max(0L, b0 - sd4Var.j()));
        if (l != null && k0 == -1) {
            b0 -= ufe.n0(y0.g(l, (kud) ic0Var.e).e);
        }
        ((rzb) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            obj = l;
            if (b0 == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    ((md4) ic0Var.c).a.w1(new bd4(2, new twb(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = l;
        }
        this.g = true;
        this.h = elapsedRealtime;
        this.b = obj;
        this.c = k0;
        this.d = L;
        this.e = b0;
        this.f = max;
        tzbVar.i(1);
        tzbVar.k(1, i);
    }
}
