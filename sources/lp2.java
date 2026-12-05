// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements dkc, ekc, ux7, rj7 {
    public final /* synthetic */ op2 a;

    public /* synthetic */ lp2(op2 op2Var) {
        this.a = op2Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        nu5 f = tadVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return tad.b;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(rfcVar, view));
    }

    @Override // rj7
    public final void g(boolean z) {
        op2 op2Var = this.a;
        op2Var.finishFragment();
        op2Var.getNotificationCenter().k(rt7.L2, Long.valueOf(-op2Var.c), null, op2Var.J, Boolean.valueOf(z));
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((rfc) obj);
    }
}
