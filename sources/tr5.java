// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tr5 extends teb {
    public final /* synthetic */ wr5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr5(wr5 wr5Var, Context context) {
        super(context);
        this.r = wr5Var;
    }

    @Override // teb, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // teb, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // teb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
    }
}
