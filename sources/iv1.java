// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iv1 extends eqd {
    public final /* synthetic */ rx1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(rx1 rx1Var, krd krdVar, Activity activity) {
        super(activity, krdVar);
        this.O = rx1Var;
    }

    public final void d() {
        int i = -(an.M(16.0f) + getMeasuredHeight());
        rx1 rx1Var = this.O;
        setTranslationY((rx1Var.e0.getTop() - rx1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // eqd, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // eqd, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
