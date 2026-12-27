// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sm5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm5 b;

    public /* synthetic */ sm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wm5Var.i();
                um5 um5Var = wm5Var.a;
                if (um5Var.getParent() != null) {
                    wm5Var.n.updateViewLayout(um5Var, wm5Var.s);
                    break;
                }
                break;
            default:
                wm5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um5 um5Var2 = wm5Var.a;
                if (um5Var2.getParent() != null) {
                    wm5Var.n.updateViewLayout(um5Var2, wm5Var.s);
                    break;
                }
                break;
        }
    }
}
