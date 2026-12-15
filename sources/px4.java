// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class px4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln0 b;

    public /* synthetic */ px4(ln0 ln0Var, byte b) {
        this.a = b;
        this.b = ln0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln0 ln0Var = this.b;
        switch (b) {
            case 0:
                ((by4) ln0Var.c).invalidate();
                break;
            default:
                ((by4) ln0Var.c).invalidate();
                break;
        }
    }
}
