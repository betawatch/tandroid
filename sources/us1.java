// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class us1 extends fpb {
    public final /* synthetic */ cv1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(activity, kqbVar);
        this.L = cv1Var;
    }

    public final void d() {
        int i = -(gl.M(16.0f) + getMeasuredHeight());
        cv1 cv1Var = this.L;
        setTranslationY((cv1Var.a0.getTop() - cv1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // fpb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // fpb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
