// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hv1 extends vod {
    public final /* synthetic */ qx1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv1(qx1 qx1Var, bqd bqdVar, Activity activity) {
        super(activity, bqdVar);
        this.O = qx1Var;
    }

    public final void d() {
        int i = -(an.M(16.0f) + getMeasuredHeight());
        qx1 qx1Var = this.O;
        setTranslationY((qx1Var.e0.getTop() - qx1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // vod, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // vod, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
