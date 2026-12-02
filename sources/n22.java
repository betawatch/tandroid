// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n22 implements g22, thc, uhc {
    public final /* synthetic */ t22 a;

    public /* synthetic */ n22(t22 t22Var) {
        this.a = t22Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(hdcVar, view);
        return Boolean.TRUE;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((hdc) obj, (View) obj2);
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
}
