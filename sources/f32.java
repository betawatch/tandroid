// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f32 implements y22, xmc, ymc {
    public final /* synthetic */ l32 a;

    public /* synthetic */ f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override // y22
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        rm3 rm3Var = l32Var.O;
        if (rm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((rm3Var.getPaddingBottom() + (rm3Var.getPaddingTop() + rm3Var.getTop())) + rm3Var.getMetadata().g.a) - bm.M(14.0f), rm3Var.getMetadata().c.a));
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(iicVar, view);
        return Boolean.TRUE;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.e0((iic) obj, (View) obj2);
    }
}
