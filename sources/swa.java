// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class swa extends kfc {
    public final /* synthetic */ xwa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swa(xwa xwaVar, lc9 lc9Var, Context context, int i, qn8 qn8Var, rtb rtbVar) {
        super(lc9Var, context, i, 0, true, qn8Var, rtbVar);
        this.Q = xwaVar;
    }

    @Override // kfc, rc9
    public final void t(od9 od9Var, int i) {
        super.t(od9Var, i);
        View view = od9Var.a;
        if (view instanceof vwa) {
            vwa vwaVar = (vwa) view;
            twa twaVar = vwaVar.w;
            boolean V0 = this.Q.V0(twaVar);
            vwaVar.c.f(V0, false);
            vwaVar.r.a(V0, false);
            vwaVar.setOnClickListener(new v29(this, twaVar, (byte) 17));
        }
    }
}
