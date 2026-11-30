// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ug5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg5 b;

    public /* synthetic */ ug5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.x = floatValue;
                wg5Var.e.setTranslationY(floatValue * hl.M(48.0f));
                wg5Var.e.setPadding(0, 0, 0, (int) (wg5Var.x * hl.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.F = floatValue2;
                wg5Var.n.setScaleX(hl.S1(0.95f, 1.0f, floatValue2));
                wg5Var.n.setScaleY(hl.S1(0.95f, 1.0f, wg5Var.F));
                lr1 lr1Var = wg5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(hl.S1(1.0f, 0.95f, wg5Var.F));
                    wg5Var.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, wg5Var.F));
                }
                wg5Var.h.setAlpha(wg5Var.F);
                break;
        }
    }
}
