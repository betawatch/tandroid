// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pr5 extends udb {
    public final /* synthetic */ sr5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr5(sr5 sr5Var, Context context) {
        super(context);
        this.r = sr5Var;
    }

    @Override // udb, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // udb, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // udb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
    }
}
