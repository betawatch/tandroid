// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tjb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ na0 g;

    public tjb(na0 na0Var, int i) {
        this.g = na0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        na0 na0Var = this.g;
        uxb uxbVar = (uxb) na0Var.e;
        tmb tmbVar = (tmb) na0Var.f;
        t84 t84Var = (t84) na0Var.a;
        xxb y0 = t84Var.y0();
        Object l = y0.p() ? null : y0.l(t84Var.A());
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? t84Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, uxbVar);
            k -= hic.i0(uxbVar.e);
            duration = hic.i0(uxbVar.d);
        }
        boolean g = t84Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            tmbVar.g(3);
            if (g && duration != -9223372036854775807L) {
                tmbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - k) / t84Var.i().a));
            }
            this.e = false;
            return;
        }
        ((rmb) na0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((o84) na0Var.c).a.t1(new f84(2, new vjb(3, i), 1003));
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
