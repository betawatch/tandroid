// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements oic, pic, lw7, gj7 {
    public final /* synthetic */ op2 a;

    public /* synthetic */ lp2(op2 op2Var) {
        this.a = op2Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(cecVar, view));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((cec) obj);
    }

    @Override // gj7
    public final void i(boolean z) {
        op2 op2Var = this.a;
        op2Var.finishFragment();
        op2Var.getNotificationCenter().k(es7.J2, Long.valueOf(-op2Var.c), null, op2Var.J, Boolean.valueOf(z));
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        gu5 f = d9dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return d9d.b;
    }
}
