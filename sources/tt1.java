// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tt1 extends msb {
    public final /* synthetic */ bw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(bw1 bw1Var, rtb rtbVar, Activity activity) {
        super(activity, rtbVar);
        this.L = bw1Var;
    }

    public final void d() {
        int i = -(ol.M(16.0f) + getMeasuredHeight());
        bw1 bw1Var = this.L;
        setTranslationY((bw1Var.a0.getTop() - bw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // msb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // msb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
