// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pw5 extends hse {
    public final /* synthetic */ qw5 H;
    public final bt3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw5(qw5 qw5Var, Context context) {
        super(context);
        this.H = qw5Var;
        this.x = new bt3(this, (byte) 21);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bt3 bt3Var = this.x;
        pm.r(bt3Var);
        if (this.y) {
            pm.i3(bt3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.x);
    }
}
