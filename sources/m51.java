// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m51 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;

    public /* synthetic */ m51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                o51Var.invalidate();
                break;
            case 1:
                o51Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                break;
            case 2:
                o51Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                break;
            case 3:
                o51Var.getClass();
                o51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                break;
            default:
                o51Var.getClass();
                o51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                break;
        }
    }
}
