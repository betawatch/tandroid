// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kh5 extends zya {
    public final /* synthetic */ nh5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh5(nh5 nh5Var, Context context) {
        super(context);
        this.r = nh5Var;
    }

    @Override // zya, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // zya, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // zya, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
    }
}
