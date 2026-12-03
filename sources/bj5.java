// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bj5 extends w0b {
    public final /* synthetic */ ej5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj5(ej5 ej5Var, Context context) {
        super(context);
        this.r = ej5Var;
    }

    @Override // w0b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // w0b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // w0b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
    }
}
