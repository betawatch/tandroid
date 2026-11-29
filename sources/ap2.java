// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap2 implements pfc, qfc, st7, fh7 {
    public final /* synthetic */ dp2 a;

    public /* synthetic */ ap2(dp2 dp2Var) {
        this.a = dp2Var;
    }

    @Override // fh7
    public final void A(boolean z) {
        dp2 dp2Var = this.a;
        dp2Var.finishFragment();
        dp2Var.getNotificationCenter().k(op7.J2, Long.valueOf(-dp2Var.c), null, dp2Var.J, Boolean.valueOf(z));
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        gs5 f = t5dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return t5d.b;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ebcVar, view));
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((ebc) obj);
    }
}
