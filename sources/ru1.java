// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ru1 extends y4c {
    public final /* synthetic */ zw1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru1(zw1 zw1Var, f6c f6cVar, Activity activity) {
        super(activity, f6cVar);
        this.O = zw1Var;
    }

    public final void d() {
        int i = -(cm.M(16.0f) + getMeasuredHeight());
        zw1 zw1Var = this.O;
        setTranslationY((zw1Var.d0.getTop() - zw1Var.p1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // y4c, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // y4c, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
