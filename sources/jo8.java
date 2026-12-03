// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo8 b;

    public /* synthetic */ jo8(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.c(true);
                break;
            default:
                mo8Var.getClass();
                mo8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.c(true);
                break;
        }
    }
}
