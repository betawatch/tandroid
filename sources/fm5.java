// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fm5 extends v6b {
    public final /* synthetic */ im5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm5(im5 im5Var, Context context) {
        super(context);
        this.r = im5Var;
    }

    @Override // v6b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // v6b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // v6b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
    }
}
