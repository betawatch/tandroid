// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
