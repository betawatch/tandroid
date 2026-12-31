// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ nb0 g;

    public rgb(nb0 nb0Var, int i) {
        this.g = nb0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        nb0 nb0Var = this.g;
        wye wyeVar = (wye) nb0Var.e;
        zjb zjbVar = (zjb) nb0Var.f;
        e84 e84Var = (e84) nb0Var.a;
        zye y0 = e84Var.y0();
        Object l = y0.p() ? null : y0.l(e84Var.A());
        int k0 = e84Var.k0();
        int L = e84Var.L();
        long k = e84Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? e84Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, wyeVar);
            k -= pjf.n0(wyeVar.e);
            duration = pjf.n0(wyeVar.d);
        }
        boolean g = e84Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            zjbVar.i(3);
            if (g && duration != -9223372036854775807L) {
                zjbVar.k(3, (int) Math.ceil((duration - k) / e84Var.j().a));
            }
            this.e = false;
            return;
        }
        ((xjb) nb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((y74) nb0Var.c).a.w1(new n74(2, new tgb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        zjbVar.i(3);
        zjbVar.k(3, i);
    }
}
