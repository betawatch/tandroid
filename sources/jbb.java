// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jbb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ mb0 g;

    public jbb(mb0 mb0Var, int i) {
        this.g = mb0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        mb0 mb0Var = this.g;
        aze azeVar = (aze) mb0Var.e;
        reb rebVar = (reb) mb0Var.f;
        m64 m64Var = (m64) mb0Var.a;
        dze y0 = m64Var.y0();
        Object l = y0.p() ? null : y0.l(m64Var.A());
        int k0 = m64Var.k0();
        int L = m64Var.L();
        long l2 = m64Var.l();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? m64Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, azeVar);
            l2 -= ojf.n0(azeVar.e);
            duration = ojf.n0(azeVar.d);
        }
        boolean j = m64Var.j();
        if (!j || duration == -9223372036854775807L || l2 < duration) {
            rebVar.i(3);
            if (j && duration != -9223372036854775807L) {
                rebVar.k(3, (int) Math.ceil((duration - l2) / m64Var.g().a));
            }
            this.e = false;
            return;
        }
        ((peb) mb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((g64) mb0Var.c).a.w1(new v54(2, new lbb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        rebVar.i(3);
        rebVar.k(3, i);
    }
}
