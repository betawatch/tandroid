// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n22 implements g22, qhc, rhc {
    public final /* synthetic */ t22 a;

    public /* synthetic */ n22(t22 t22Var) {
        this.a = t22Var;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(fdcVar, view);
        return Boolean.TRUE;
    }

    @Override // g22
    public final float get() {
        t22 t22Var = this.a;
        float bottom = t22Var.L.getBottom();
        bl3 bl3Var = t22Var.O;
        if (bl3Var == null) {
            return bottom;
        }
        return Math.max(bottom, gl.S1(bottom, ((bl3Var.getPaddingBottom() + (bl3Var.getPaddingTop() + bl3Var.getTop())) + bl3Var.getMetadata().g.a) - gl.M(14.0f), bl3Var.getMetadata().c.a));
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((fdc) obj, (View) obj2);
    }
}
