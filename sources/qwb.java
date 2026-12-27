// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qwb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ ic0 h;

    public qwb(ic0 ic0Var, int i) {
        this.h = ic0Var;
        this.a = i;
    }

    public final void a() {
        ic0 ic0Var = this.h;
        tzb tzbVar = (tzb) ic0Var.f;
        sd4 sd4Var = (sd4) ic0Var.a;
        if (!sd4Var.g()) {
            if (this.f) {
                tzbVar.i(2);
            }
            this.f = false;
            return;
        }
        nud y0 = sd4Var.y0();
        Object l = y0.p() ? null : y0.l(sd4Var.A());
        int k0 = sd4Var.k0();
        int L = sd4Var.L();
        long j = sd4Var.j();
        if (l != null && k0 == -1) {
            j -= ufe.n0(y0.g(l, (kud) ic0Var.e).e);
        }
        ((rzb) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && j == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((md4) ic0Var.c).a.w1(new bd4(2, new twb(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = j;
        tzbVar.i(2);
        tzbVar.k(2, i);
    }
}
