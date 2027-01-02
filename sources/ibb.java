// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ibb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ mb0 i;

    public ibb(mb0 mb0Var, int i) {
        this.i = mb0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        mb0 mb0Var = this.i;
        reb rebVar = (reb) mb0Var.f;
        m64 m64Var = (m64) mb0Var.a;
        if (m64Var.h() != 2 || !m64Var.s() || m64Var.v0() != 0) {
            if (this.g) {
                rebVar.i(1);
            }
            this.g = false;
            return;
        }
        dze y0 = m64Var.y0();
        Object l = y0.p() ? null : y0.l(m64Var.A());
        int k0 = m64Var.k0();
        int L = m64Var.L();
        long b0 = m64Var.b0();
        long max = Math.max(0L, m64Var.o() - Math.max(0L, b0 - m64Var.l()));
        if (l != null && k0 == -1) {
            b0 -= ojf.n0(y0.g(l, (aze) mb0Var.e).e);
        }
        ((peb) mb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            obj = l;
            if (b0 == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    ((g64) mb0Var.c).a.w1(new v54(2, new lbb(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = l;
        }
        this.g = true;
        this.h = elapsedRealtime;
        this.b = obj;
        this.c = k0;
        this.d = L;
        this.e = b0;
        this.f = max;
        rebVar.i(1);
        rebVar.k(1, i);
    }
}
