// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th5 b;

    public /* synthetic */ rh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.x = floatValue;
                th5Var.e.setTranslationY(floatValue * gl.M(48.0f));
                th5Var.e.setPadding(0, 0, 0, (int) (th5Var.x * gl.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.F = floatValue2;
                th5Var.n.setScaleX(gl.S1(0.95f, 1.0f, floatValue2));
                th5Var.n.setScaleY(gl.S1(0.95f, 1.0f, th5Var.F));
                wr1 wr1Var = th5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, th5Var.F));
                    th5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, th5Var.F));
                }
                th5Var.h.setAlpha(th5Var.F);
                break;
        }
    }
}
