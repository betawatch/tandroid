// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ox4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln0 b;

    public /* synthetic */ ox4(ln0 ln0Var, byte b) {
        this.a = b;
        this.b = ln0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln0 ln0Var = this.b;
        switch (b) {
            case 0:
                ((ay4) ln0Var.c).invalidate();
                break;
            default:
                ((ay4) ln0Var.c).invalidate();
                break;
        }
    }
}
