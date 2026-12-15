// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;

    public /* synthetic */ os7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt7Var.f2();
                break;
            default:
                mt7Var.q1();
                break;
        }
    }
}
