// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cj5 extends x0b {
    public final /* synthetic */ fj5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj5(fj5 fj5Var, Context context) {
        super(context);
        this.r = fj5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
    }
}
