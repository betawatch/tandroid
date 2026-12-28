// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gl5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ il5 b;

    public /* synthetic */ gl5(il5 il5Var, byte b) {
        this.a = b;
        this.b = il5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vh1 vh1Var;
        ov ovVar;
        byte b = this.a;
        il5 il5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il5Var.x = floatValue;
                il5Var.e.setTranslationY(floatValue * nm.M(48.0f));
                il5Var.e.setPadding(0, 0, 0, (int) (il5Var.x * nm.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il5Var.I = floatValue2;
                il5Var.n.setScaleX(nm.V1(0.95f, 1.0f, floatValue2));
                il5Var.n.setScaleY(nm.V1(0.95f, 1.0f, il5Var.I));
                ns1 ns1Var = il5Var.f;
                if (ns1Var != null && (vh1Var = ns1Var.a) != null && (ovVar = vh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, il5Var.I));
                    il5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, il5Var.I));
                }
                il5Var.h.setAlpha(il5Var.I);
                break;
        }
    }
}
