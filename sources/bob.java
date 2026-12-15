// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ za0 g;

    public bob(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        za0 za0Var = this.g;
        g2c g2cVar = (g2c) za0Var.e;
        crb crbVar = (crb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        j2c y0 = r94Var.y0();
        Object l = y0.p() ? null : y0.l(r94Var.A());
        int k0 = r94Var.k0();
        int L = r94Var.L();
        long n = r94Var.n();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? r94Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, g2cVar);
            n -= pmc.i0(g2cVar.e);
            duration = pmc.i0(g2cVar.d);
        }
        boolean k = r94Var.k();
        if (!k || duration == -9223372036854775807L || n < duration) {
            crbVar.g(3);
            if (k && duration != -9223372036854775807L) {
                crbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - n) / r94Var.e().a));
            }
            this.e = false;
            return;
        }
        ((arb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((m94) za0Var.c).a.t1(new d94(2, new dob(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        crbVar.g(3);
        crbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
