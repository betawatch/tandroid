// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg5 b;

    public /* synthetic */ bg5(fg5 fg5Var, byte b) {
        this.a = b;
        this.b = fg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fg5 fg5Var = this.b;
        switch (b) {
            case 0:
                fg5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg5Var.i();
                dg5 dg5Var = fg5Var.a;
                if (dg5Var.getParent() != null) {
                    fg5Var.n.updateViewLayout(dg5Var, fg5Var.s);
                    break;
                }
                break;
            default:
                fg5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg5 dg5Var2 = fg5Var.a;
                if (dg5Var2.getParent() != null) {
                    fg5Var.n.updateViewLayout(dg5Var2, fg5Var.s);
                    break;
                }
                break;
        }
    }
}
