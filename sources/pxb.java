// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ ic0 g;

    public pxb(ic0 ic0Var, int i) {
        this.g = ic0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        ic0 ic0Var = this.g;
        xvd xvdVar = (xvd) ic0Var.e;
        a1c a1cVar = (a1c) ic0Var.f;
        td4 td4Var = (td4) ic0Var.a;
        awd y0 = td4Var.y0();
        Object l = y0.p() ? null : y0.l(td4Var.A());
        int k0 = td4Var.k0();
        int L = td4Var.L();
        long j = td4Var.j();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? td4Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, xvdVar);
            j -= ghe.n0(xvdVar.e);
            duration = ghe.n0(xvdVar.d);
        }
        boolean g = td4Var.g();
        if (!g || duration == -9223372036854775807L || j < duration) {
            a1cVar.i(3);
            if (g && duration != -9223372036854775807L) {
                a1cVar.k(3, (int) Math.ceil((duration - j) / td4Var.k().a));
            }
            this.e = false;
            return;
        }
        ((y0c) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((nd4) ic0Var.c).a.w1(new cd4(2, new rxb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        a1cVar.i(3);
        a1cVar.k(3, i);
    }
}
