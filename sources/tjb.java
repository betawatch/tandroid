// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ oa0 g;

    public tjb(oa0 oa0Var, int i) {
        this.g = oa0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        oa0 oa0Var = this.g;
        txb txbVar = (txb) oa0Var.e;
        tmb tmbVar = (tmb) oa0Var.f;
        u84 u84Var = (u84) oa0Var.a;
        wxb y0 = u84Var.y0();
        Object l = y0.p() ? null : y0.l(u84Var.A());
        int k0 = u84Var.k0();
        int L = u84Var.L();
        long k = u84Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? u84Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, txbVar);
            k -= hic.i0(txbVar.e);
            duration = hic.i0(txbVar.d);
        }
        boolean g = u84Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            tmbVar.g(3);
            if (g && duration != -9223372036854775807L) {
                tmbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - k) / u84Var.i().a));
            }
            this.e = false;
            return;
        }
        ((rmb) oa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((p84) oa0Var.c).a.t1(new g84(2, new vjb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        tmbVar.g(3);
        tmbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
