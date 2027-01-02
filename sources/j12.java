// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j12 implements c12, vjf, wjf {
    public final /* synthetic */ p12 a;

    public /* synthetic */ j12(p12 p12Var) {
        this.a = p12Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(zefVar, view);
        return Boolean.TRUE;
    }

    @Override // c12
    public final float get() {
        p12 p12Var = this.a;
        float bottom = p12Var.O.getBottom();
        gk3 gk3Var = p12Var.R;
        if (gk3Var == null) {
            return bottom;
        }
        return Math.max(bottom, pm.V1(bottom, ((gk3Var.getPaddingBottom() + (gk3Var.getPaddingTop() + gk3Var.getTop())) + gk3Var.getMetadata().g.a) - pm.M(14.0f), gk3Var.getMetadata().c.a));
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((zef) obj, (View) obj2);
    }
}
