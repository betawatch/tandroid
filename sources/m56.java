// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m56 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p56 b;
    public final /* synthetic */ o56 c;

    public /* synthetic */ m56(p56 p56Var, o56 o56Var, byte b) {
        this.a = b;
        this.b = p56Var;
        this.c = o56Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o56 o56Var = this.c;
        p56 p56Var = this.b;
        switch (b) {
            case 0:
                o56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p56Var.invalidate();
                break;
            default:
                p56Var.getClass();
                o56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p56Var.invalidate();
                break;
        }
    }
}
