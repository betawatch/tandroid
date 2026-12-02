// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ nd5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd5Var.i();
                pd5 pd5Var = rd5Var.a;
                if (pd5Var.getParent() != null) {
                    rd5Var.n.updateViewLayout(pd5Var, rd5Var.s);
                    break;
                }
                break;
            default:
                rd5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd5 pd5Var2 = rd5Var.a;
                if (pd5Var2.getParent() != null) {
                    rd5Var.n.updateViewLayout(pd5Var2, rd5Var.s);
                    break;
                }
                break;
        }
    }
}
