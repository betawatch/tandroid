// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tt1 extends aub {
    public final /* synthetic */ bw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(activity, hvbVar);
        this.L = bw1Var;
    }

    public final void d() {
        int i = -(pl.M(16.0f) + getMeasuredHeight());
        bw1 bw1Var = this.L;
        setTranslationY((bw1Var.a0.getTop() - bw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // aub, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // aub, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
