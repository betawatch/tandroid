// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bq9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq9 b;

    public /* synthetic */ bq9(qq9 qq9Var, byte b) {
        this.a = b;
        this.b = qq9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq9Var.I0();
                qq9Var.T.setTranslationX(nm.Y1(qq9Var.M, qq9Var.K[0] - qq9Var.L[0], 0));
                qq9Var.T.setTranslationY(nm.Y1(qq9Var.M, qq9Var.K[1] - qq9Var.L[1], 0));
                qq9Var.S.invalidate();
                break;
            default:
                qq9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq9Var.k0();
                break;
        }
    }
}
