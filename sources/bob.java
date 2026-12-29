// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ sb0 g;

    public bob(sb0 sb0Var, int i) {
        this.g = sb0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        sb0 sb0Var = this.g;
        aqe aqeVar = (aqe) sb0Var.e;
        krb krbVar = (krb) sb0Var.f;
        fa4 fa4Var = (fa4) sb0Var.a;
        dqe y0 = fa4Var.y0();
        Object l = y0.p() ? null : y0.l(fa4Var.A());
        int k0 = fa4Var.k0();
        int L = fa4Var.L();
        long k = fa4Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? fa4Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, aqeVar);
            k -= lbf.n0(aqeVar.e);
            duration = lbf.n0(aqeVar.d);
        }
        boolean g = fa4Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            krbVar.i(3);
            if (g && duration != -9223372036854775807L) {
                krbVar.k(3, (int) Math.ceil((duration - k) / fa4Var.j().a));
            }
            this.e = false;
            return;
        }
        ((irb) sb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((z94) sb0Var.c).a.w1(new o94(2, new dob(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        krbVar.i(3);
        krbVar.k(3, i);
    }
}
