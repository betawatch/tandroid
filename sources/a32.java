// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements t22, nic, oic {
    public final /* synthetic */ g32 a;

    public /* synthetic */ a32(g32 g32Var) {
        this.a = g32Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(becVar, view);
        return Boolean.TRUE;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((bec) obj, (View) obj2);
    }

    @Override // t22
    public final float get() {
        g32 g32Var = this.a;
        float bottom = g32Var.L.getBottom();
        ul3 ul3Var = g32Var.O;
        if (ul3Var == null) {
            return bottom;
        }
        return Math.max(bottom, ol.S1(bottom, ((ul3Var.getPaddingBottom() + (ul3Var.getPaddingTop() + ul3Var.getTop())) + ul3Var.getMetadata().g.a) - ol.M(14.0f), ul3Var.getMetadata().c.a));
    }
}
