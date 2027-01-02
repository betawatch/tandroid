// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class os1 extends ste {
    public final /* synthetic */ ku1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(ku1 ku1Var, ave aveVar, Activity activity) {
        super(activity, aveVar);
        this.O = ku1Var;
    }

    public final void d() {
        int i = -(pm.M(16.0f) + getMeasuredHeight());
        ku1 ku1Var = this.O;
        setTranslationY((ku1Var.e0.getTop() - ku1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // ste, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // ste, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
