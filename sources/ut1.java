// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ut1 extends nsb {
    public final /* synthetic */ cw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(cw1 cw1Var, stb stbVar, Activity activity) {
        super(activity, stbVar);
        this.L = cw1Var;
    }

    public final void d() {
        int i = -(pl.M(16.0f) + getMeasuredHeight());
        cw1 cw1Var = this.L;
        setTranslationY((cw1Var.a0.getTop() - cw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // nsb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // nsb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
