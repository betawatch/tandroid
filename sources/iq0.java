// default package

import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class iq0 {
    public final RectF a = new RectF();
    public final un b;
    public final un c;
    public final un d;
    public final un e;
    public final tm f;
    public final tm g;
    public final un h;
    public final un i;
    public final u51 j;
    public final Paint k;
    public final wo l;
    public int m;
    public final km9 n;
    public final qh2 o;
    public final af1 p;

    public iq0(kq0 kq0Var) {
        q33 q33Var = q33.h;
        this.b = new un(kq0Var, 0L, 320L, q33Var);
        this.c = new un(kq0Var, 0L, 320L, q33Var);
        this.d = new un(kq0Var, 0L, 320L, q33Var);
        this.e = new un(kq0Var, 0L, 320L, q33Var);
        this.f = new tm(kq0Var, 320L, q33Var, 0);
        this.g = new tm(kq0Var, 320L, q33Var, 0);
        this.h = new un(kq0Var, 0L, 320L, q33Var);
        this.i = new un(kq0Var, 0L, 320L, q33Var);
        this.j = new u51(kq0Var);
        this.k = new Paint(1);
        wo woVar = new wo(true, false, true);
        this.l = woVar;
        km9 W = eve.W(0, 9, 9);
        this.n = W;
        qh2 qh2Var = new qh2(-1);
        this.o = qh2Var;
        af1 af1Var = new af1();
        this.p = af1Var;
        woVar.b = 17;
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.N = pm.q.x << 2;
        woVar.q(true);
        woVar.setCallback(kq0Var);
        qh2Var.setCallback(kq0Var);
        W.setCallback(kq0Var);
        af1Var.l = true;
        af1Var.m = 2.0f;
    }
}
