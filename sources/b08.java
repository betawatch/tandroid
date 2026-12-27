// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;

    public /* synthetic */ b08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y08Var.m2();
                break;
            default:
                y08Var.v1();
                break;
        }
    }
}
