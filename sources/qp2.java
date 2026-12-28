// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp2 implements b8f, c8f, c08, ol7 {
    public final /* synthetic */ tp2 a;

    public /* synthetic */ qp2(tp2 tp2Var) {
        this.a = tp2Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(d3fVar, view));
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((d3f) obj);
    }

    @Override // ol7
    public final void n(boolean z) {
        tp2 tp2Var = this.a;
        tp2Var.finishFragment();
        tp2Var.getNotificationCenter().k(yv7.L2, Long.valueOf(-tp2Var.c), null, tp2Var.M, Boolean.valueOf(z));
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        dx5 f = g0gVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return g0g.b;
    }
}
