// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev9 b;

    public /* synthetic */ ru9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ev9Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                poa poaVar = ev9Var.I;
                if (poaVar.getTitleTextView() != null) {
                    poaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ev9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ev9Var.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev9Var.f.requestLayout();
                break;
        }
    }
}
