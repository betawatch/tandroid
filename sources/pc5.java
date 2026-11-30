// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pc5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc5 b;

    public /* synthetic */ pc5(tc5 tc5Var, byte b) {
        this.a = b;
        this.b = tc5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tc5 tc5Var = this.b;
        switch (b) {
            case 0:
                tc5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc5Var.i();
                rc5 rc5Var = tc5Var.a;
                if (rc5Var.getParent() != null) {
                    tc5Var.n.updateViewLayout(rc5Var, tc5Var.s);
                    break;
                }
                break;
            default:
                tc5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc5 rc5Var2 = tc5Var.a;
                if (rc5Var2.getParent() != null) {
                    tc5Var.n.updateViewLayout(rc5Var2, tc5Var.s);
                    break;
                }
                break;
        }
    }
}
