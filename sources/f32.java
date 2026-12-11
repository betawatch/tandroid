// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f32 implements y22, vkc, wkc {
    public final /* synthetic */ l32 a;

    public /* synthetic */ f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override // y22
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        dm3 dm3Var = l32Var.O;
        if (dm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, am.U1(bottom, ((dm3Var.getPaddingBottom() + (dm3Var.getPaddingTop() + dm3Var.getTop())) + dm3Var.getMetadata().g.a) - am.M(14.0f), dm3Var.getMetadata().c.a));
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(ggcVar, view);
        return Boolean.TRUE;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((ggc) obj, (View) obj2);
    }
}
