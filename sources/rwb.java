// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rwb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ ic0 g;

    public rwb(ic0 ic0Var, int i) {
        this.g = ic0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        ic0 ic0Var = this.g;
        kud kudVar = (kud) ic0Var.e;
        tzb tzbVar = (tzb) ic0Var.f;
        sd4 sd4Var = (sd4) ic0Var.a;
        nud y0 = sd4Var.y0();
        Object l = y0.p() ? null : y0.l(sd4Var.A());
        int k0 = sd4Var.k0();
        int L = sd4Var.L();
        long j = sd4Var.j();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? sd4Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, kudVar);
            j -= ufe.n0(kudVar.e);
            duration = ufe.n0(kudVar.d);
        }
        boolean g = sd4Var.g();
        if (!g || duration == -9223372036854775807L || j < duration) {
            tzbVar.i(3);
            if (g && duration != -9223372036854775807L) {
                tzbVar.k(3, (int) Math.ceil((duration - j) / sd4Var.k().a));
            }
            this.e = false;
            return;
        }
        ((rzb) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((md4) ic0Var.c).a.w1(new bd4(2, new twb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        tzbVar.i(3);
        tzbVar.k(3, i);
    }
}
