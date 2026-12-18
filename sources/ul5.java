// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ul5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ ul5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl5Var.i();
                wl5 wl5Var = yl5Var.a;
                if (wl5Var.getParent() != null) {
                    yl5Var.n.updateViewLayout(wl5Var, yl5Var.s);
                    break;
                }
                break;
            default:
                yl5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl5 wl5Var2 = yl5Var.a;
                if (wl5Var2.getParent() != null) {
                    yl5Var.n.updateViewLayout(wl5Var2, yl5Var.s);
                    break;
                }
                break;
        }
    }
}
