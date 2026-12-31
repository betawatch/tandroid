// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ui5 extends gya {
    public final /* synthetic */ wi5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui5(wi5 wi5Var, Context context) {
        super(context);
        this.r = wi5Var;
    }

    @Override // gya, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // gya, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // gya, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
    }
}
