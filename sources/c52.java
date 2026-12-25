// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c52 implements v42, axc, bxc {
    public final /* synthetic */ i52 a;

    public /* synthetic */ c52(i52 i52Var) {
        this.a = i52Var;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(yrcVar, view);
        return Boolean.TRUE;
    }

    @Override // v42
    public final float get() {
        i52 i52Var = this.a;
        float bottom = i52Var.O.getBottom();
        hq3 hq3Var = i52Var.R;
        if (hq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, cn.V1(bottom, ((hq3Var.getPaddingBottom() + (hq3Var.getPaddingTop() + hq3Var.getTop())) + hq3Var.getMetadata().g.a) - cn.M(14.0f), hq3Var.getMetadata().c.a));
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((yrc) obj, (View) obj2);
    }
}
