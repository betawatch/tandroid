// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf1 b;

    public /* synthetic */ qf1(rf1 rf1Var, byte b) {
        this.a = b;
        this.b = rf1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rf1 rf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rf1Var.n = floatValue;
                rf1Var.f.setTranslationX(floatValue * hm.L(16.0f));
                rf1Var.d.setAlpha(rf1Var.n);
                break;
            default:
                rf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = brb.z6;
                wqb wqbVar = rf1Var.b;
                int f = co2.f(rf1Var.F, brb.v0(i, wqbVar), brb.v0(brb.n6, wqbVar));
                rf1Var.e.b(f);
                rf1Var.f.setTextColor(f);
                break;
        }
    }
}
