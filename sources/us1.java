// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class us1 extends nqb {
    public final /* synthetic */ cv1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(cv1 cv1Var, trb trbVar, Activity activity) {
        super(activity, trbVar);
        this.L = cv1Var;
    }

    public final void d() {
        int i = -(hl.M(16.0f) + getMeasuredHeight());
        cv1 cv1Var = this.L;
        setTranslationY((cv1Var.a0.getTop() - cv1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // nqb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // nqb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
