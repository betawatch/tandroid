// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dob {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ za0 g;

    public dob(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        za0 za0Var = this.g;
        i2c i2cVar = (i2c) za0Var.e;
        erb erbVar = (erb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        l2c y0 = r94Var.y0();
        Object l = y0.p() ? null : y0.l(r94Var.A());
        int k0 = r94Var.k0();
        int L = r94Var.L();
        long n = r94Var.n();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? r94Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, i2cVar);
            n -= smc.i0(i2cVar.e);
            duration = smc.i0(i2cVar.d);
        }
        boolean k = r94Var.k();
        if (!k || duration == -9223372036854775807L || n < duration) {
            erbVar.g(3);
            if (k && duration != -9223372036854775807L) {
                erbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - n) / r94Var.e().a));
            }
            this.e = false;
            return;
        }
        ((crb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((m94) za0Var.c).a.t1(new d94(2, new fob(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        erbVar.g(3);
        erbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
