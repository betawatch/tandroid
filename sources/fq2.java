// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq2 implements omc, pmc, sz7, nl7 {
    public final /* synthetic */ iq2 a;

    public /* synthetic */ fq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(zhcVar, view));
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((zhc) obj);
    }

    @Override // nl7
    public final void n(boolean z) {
        iq2 iq2Var = this.a;
        iq2Var.finishFragment();
        iq2Var.getNotificationCenter().k(ov7.L2, Long.valueOf(-iq2Var.c), null, iq2Var.J, Boolean.valueOf(z));
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 f = eddVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return edd.b;
    }
}
