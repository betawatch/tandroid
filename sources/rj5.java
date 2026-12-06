// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rj5 extends t2b {
    public final /* synthetic */ uj5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj5(uj5 uj5Var, Context context) {
        super(context);
        this.r = uj5Var;
    }

    @Override // t2b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // t2b, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // t2b, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
    }
}
