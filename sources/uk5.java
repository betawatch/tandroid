// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uk5 extends k3b {
    public final /* synthetic */ xk5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk5(xk5 xk5Var, Context context) {
        super(context);
        this.r = xk5Var;
    }

    @Override // k3b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // k3b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // k3b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
    }
}
