// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tt1 extends qhe {
    public final /* synthetic */ yv1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(yv1 yv1Var, wie wieVar, Activity activity) {
        super(activity, wieVar);
        this.O = yv1Var;
    }

    public final void d() {
        int i = -(nm.M(16.0f) + getMeasuredHeight());
        yv1 yv1Var = this.O;
        setTranslationY((yv1Var.e0.getTop() - yv1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // qhe, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // qhe, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
