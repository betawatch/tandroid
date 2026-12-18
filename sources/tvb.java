// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tvb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ kb0 i;

    public tvb(kb0 kb0Var, int i) {
        this.i = kb0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        kb0 kb0Var = this.i;
        fzb fzbVar = (fzb) kb0Var.f;
        vc4 vc4Var = (vc4) kb0Var.a;
        if (vc4Var.h() != 2 || !vc4Var.s() || vc4Var.v0() != 0) {
            if (this.g) {
                fzbVar.i(1);
            }
            this.g = false;
            return;
        }
        uac y0 = vc4Var.y0();
        Object l = y0.p() ? null : y0.l(vc4Var.A());
        int k0 = vc4Var.k0();
        int L = vc4Var.L();
        long b0 = vc4Var.b0();
        long max = Math.max(0L, vc4Var.o() - Math.max(0L, b0 - vc4Var.k()));
        if (l != null && k0 == -1) {
            b0 -= ovc.n0(y0.g(l, (rac) kb0Var.e).e);
        }
        ((dzb) kb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            obj = l;
            if (b0 == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    ((pc4) kb0Var.c).a.w1(new dc4(2, new xvb(1, i), 1003));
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
        fzbVar.i(1);
        fzbVar.k(1, i);
    }
}
