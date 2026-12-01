// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hi5 extends e0b {
    public final /* synthetic */ ki5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi5(ki5 ki5Var, Context context) {
        super(context);
        this.r = ki5Var;
    }

    @Override // e0b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // e0b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // e0b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
    }
}
