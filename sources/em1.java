// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ em1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Sc();
                break;
            case 1:
                ov1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.N7();
                break;
            case 2:
                ov1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.N7();
                break;
            case 3:
                ov1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Sc();
                break;
            default:
                ov1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu1 cu1Var = ov1Var.m1;
                if (cu1Var != null) {
                    cu1Var.invalidate();
                    ov1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
