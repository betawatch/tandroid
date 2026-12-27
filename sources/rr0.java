// default package

import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rr0 {
    public final RectF a = new RectF();
    public final go b;
    public final go c;
    public final go d;
    public final go e;
    public final en f;
    public final en g;
    public final go h;
    public final go i;
    public final o71 j;
    public final Paint k;
    public final hp l;
    public int m;
    public final f3a n;
    public final km2 o;
    public final ch1 p;

    public rr0(tr0 tr0Var) {
        c93 c93Var = c93.h;
        this.b = new go(tr0Var, 0L, 320L, c93Var);
        this.c = new go(tr0Var, 0L, 320L, c93Var);
        this.d = new go(tr0Var, 0L, 320L, c93Var);
        this.e = new go(tr0Var, 0L, 320L, c93Var);
        this.f = new en(tr0Var, 320L, c93Var, 0);
        this.g = new en(tr0Var, 320L, c93Var, 0);
        this.h = new go(tr0Var, 0L, 320L, c93Var);
        this.i = new go(tr0Var, 0L, 320L, c93Var);
        this.j = new o71(tr0Var);
        this.k = new Paint(1);
        hp hpVar = new hp(true, false, true);
        this.l = hpVar;
        f3a W = fqd.W(0, 9, 9);
        this.n = W;
        km2 km2Var = new km2(-1);
        this.o = km2Var;
        ch1 ch1Var = new ch1();
        this.p = ch1Var;
        hpVar.b = 17;
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.N = an.q.x << 2;
        hpVar.q(true);
        hpVar.setCallback(tr0Var);
        km2Var.setCallback(tr0Var);
        W.setCallback(tr0Var);
        ch1Var.l = true;
        ch1Var.m = 2.0f;
    }
}
