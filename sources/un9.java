// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class un9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko9 b;

    public /* synthetic */ un9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko9Var.B0();
                ko9Var.Q.setTranslationX(am.X1(ko9Var.J, ko9Var.H[0] - ko9Var.I[0], 0));
                ko9Var.Q.setTranslationY(am.X1(ko9Var.J, ko9Var.H[1] - ko9Var.I[1], 0));
                ko9Var.P.invalidate();
                break;
            default:
                ko9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko9Var.d0();
                break;
        }
    }
}
