// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f32 implements y22, omc, pmc {
    public final /* synthetic */ l32 a;

    public /* synthetic */ f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override // y22
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        qm3 qm3Var = l32Var.O;
        if (qm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((qm3Var.getPaddingBottom() + (qm3Var.getPaddingTop() + qm3Var.getTop())) + qm3Var.getMetadata().g.a) - bm.M(14.0f), qm3Var.getMetadata().c.a));
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(zhcVar, view);
        return Boolean.TRUE;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.e0((zhc) obj, (View) obj2);
    }
}
