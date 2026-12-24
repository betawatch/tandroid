// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pv1 extends a7c {
    public final /* synthetic */ yx1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv1(yx1 yx1Var, h8c h8cVar, Activity activity) {
        super(activity, h8cVar);
        this.O = yx1Var;
    }

    public final void d() {
        int i = -(cn.M(16.0f) + getMeasuredHeight());
        yx1 yx1Var = this.O;
        setTranslationY((yx1Var.e0.getTop() - yx1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // a7c, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // a7c, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
