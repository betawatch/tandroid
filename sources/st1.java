// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class st1 extends qpb {
    public final /* synthetic */ zv1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(activity, wqbVar);
        this.L = zv1Var;
    }

    public final void d() {
        int i = -(hm.L(16.0f) + getMeasuredHeight());
        zv1 zv1Var = this.L;
        setTranslationY((zv1Var.a0.getTop() - zv1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // qpb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // qpb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
