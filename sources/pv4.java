// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm0 b;

    public /* synthetic */ pv4(nm0 nm0Var, byte b) {
        this.a = b;
        this.b = nm0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                ((zv4) nm0Var.c).invalidate();
                break;
            default:
                ((zv4) nm0Var.c).invalidate();
                break;
        }
    }
}
