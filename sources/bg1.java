// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg1 b;

    public /* synthetic */ bg1(cg1 cg1Var, byte b) {
        this.a = b;
        this.b = cg1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cg1 cg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg1Var.n = floatValue;
                cg1Var.f.setTranslationX(floatValue * bm.M(16.0f));
                cg1Var.d.setAlpha(cg1Var.n);
                break;
            default:
                cg1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = nwb.z6;
                iwb iwbVar = cg1Var.b;
                int f = vo2.f(cg1Var.F, nwb.w0(i, iwbVar), nwb.w0(nwb.n6, iwbVar));
                cg1Var.e.b(f);
                cg1Var.f.setTextColor(f);
                break;
        }
    }
}
