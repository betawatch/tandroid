// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lj5 extends k2b {
    public final /* synthetic */ oj5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj5(oj5 oj5Var, Context context) {
        super(context);
        this.r = oj5Var;
    }

    @Override // k2b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // k2b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // k2b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
    }
}
