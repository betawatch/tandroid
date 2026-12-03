// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dj5 extends x0b {
    public final /* synthetic */ gj5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj5(gj5 gj5Var, Context context) {
        super(context);
        this.r = gj5Var;
    }

    @Override // x0b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // x0b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // x0b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
    }
}
