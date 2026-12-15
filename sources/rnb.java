// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ za0 g;

    public rnb(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        za0 za0Var = this.g;
        x1c x1cVar = (x1c) za0Var.e;
        rqb rqbVar = (rqb) za0Var.f;
        o94 o94Var = (o94) za0Var.a;
        a2c y0 = o94Var.y0();
        Object l = y0.p() ? null : y0.l(o94Var.A());
        int k0 = o94Var.k0();
        int L = o94Var.L();
        long n = o94Var.n();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? o94Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, x1cVar);
            n -= gmc.i0(x1cVar.e);
            duration = gmc.i0(x1cVar.d);
        }
        boolean k = o94Var.k();
        if (!k || duration == -9223372036854775807L || n < duration) {
            rqbVar.g(3);
            if (k && duration != -9223372036854775807L) {
                rqbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - n) / o94Var.e().a));
            }
            this.e = false;
            return;
        }
        ((pqb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((j94) za0Var.c).a.t1(new a94(2, new tnb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        rqbVar.g(3);
        rqbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
