// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm0 b;

    public /* synthetic */ ov4(nm0 nm0Var, byte b) {
        this.a = b;
        this.b = nm0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                ((yv4) nm0Var.c).invalidate();
                break;
            default:
                ((yv4) nm0Var.c).invalidate();
                break;
        }
    }
}
