// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements t22, oic, pic {
    public final /* synthetic */ g32 a;

    public /* synthetic */ a32(g32 g32Var) {
        this.a = g32Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(cecVar, view);
        return Boolean.TRUE;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((cec) obj, (View) obj2);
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
