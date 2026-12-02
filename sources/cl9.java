// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cl9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl9 b;

    public /* synthetic */ cl9(rl9 rl9Var, byte b) {
        this.a = b;
        this.b = rl9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                rl9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl9Var.A0();
                rl9Var.Q.setTranslationX(gl.V1(rl9Var.J, rl9Var.H[0] - rl9Var.I[0], 0));
                rl9Var.Q.setTranslationY(gl.V1(rl9Var.J, rl9Var.H[1] - rl9Var.I[1], 0));
                rl9Var.P.invalidate();
                break;
            default:
                rl9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl9Var.c0();
                break;
        }
    }
}
