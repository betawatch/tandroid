// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq2 implements vmc, wmc, vz7, ql7 {
    public final /* synthetic */ iq2 a;

    public /* synthetic */ fq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(gicVar, view));
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((gic) obj);
    }

    @Override // ql7
    public final void n(boolean z) {
        iq2 iq2Var = this.a;
        iq2Var.finishFragment();
        iq2Var.getNotificationCenter().k(rv7.L2, Long.valueOf(-iq2Var.c), null, iq2Var.J, Boolean.valueOf(z));
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 f = nddVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return ndd.b;
    }
}
