// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bh5 extends zxa {
    public final /* synthetic */ eh5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh5(eh5 eh5Var, Context context) {
        super(context);
        this.r = eh5Var;
    }

    @Override // zxa, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // zxa, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // zxa, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
    }
}
