// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cu1 extends dvb {
    public final /* synthetic */ kw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu1(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(activity, iwbVar);
        this.L = kw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        kw1 kw1Var = this.L;
        setTranslationY((kw1Var.a0.getTop() - kw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // dvb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // dvb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
