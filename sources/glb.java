// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class glb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ oa0 g;

    public glb(oa0 oa0Var, int i) {
        this.g = oa0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        oa0 oa0Var = this.g;
        kzb kzbVar = (kzb) oa0Var.e;
        gob gobVar = (gob) oa0Var.f;
        t84 t84Var = (t84) oa0Var.a;
        nzb y0 = t84Var.y0();
        Object l = y0.p() ? null : y0.l(t84Var.A());
        int k0 = t84Var.k0();
        int L = t84Var.L();
        long k = t84Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? t84Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, kzbVar);
            k -= wjc.i0(kzbVar.e);
            duration = wjc.i0(kzbVar.d);
        }
        boolean g = t84Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            gobVar.g(3);
            if (g && duration != -9223372036854775807L) {
                gobVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - k) / t84Var.i().a));
            }
            this.e = false;
            return;
        }
        ((eob) oa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((o84) oa0Var.c).a.t1(new f84(2, new ilb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        gobVar.g(3);
        gobVar.a.sendEmptyMessageDelayed(3, i);
    }
}
