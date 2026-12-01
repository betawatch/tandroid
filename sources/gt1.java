// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gt1 extends srb {
    public final /* synthetic */ ov1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(ov1 ov1Var, ysb ysbVar, Activity activity) {
        super(activity, ysbVar);
        this.L = ov1Var;
    }

    public final void d() {
        int i = -(gl.M(16.0f) + getMeasuredHeight());
        ov1 ov1Var = this.L;
        setTranslationY((ov1Var.a0.getTop() - ov1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // srb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // srb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
