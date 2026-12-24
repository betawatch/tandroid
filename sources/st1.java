// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class st1 extends ezb {
    public final /* synthetic */ zv1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(zv1 zv1Var, k0c k0cVar, Activity activity) {
        super(activity, k0cVar);
        this.L = zv1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        zv1 zv1Var = this.L;
        setTranslationY((zv1Var.b0.getTop() - zv1Var.n1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // ezb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // ezb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
