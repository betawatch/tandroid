// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh5 b;

    public /* synthetic */ bh5(fh5 fh5Var, byte b) {
        this.a = b;
        this.b = fh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                fh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh5Var.i();
                dh5 dh5Var = fh5Var.a;
                if (dh5Var.getParent() != null) {
                    fh5Var.n.updateViewLayout(dh5Var, fh5Var.s);
                    break;
                }
                break;
            default:
                fh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh5 dh5Var2 = fh5Var.a;
                if (dh5Var2.getParent() != null) {
                    fh5Var.n.updateViewLayout(dh5Var2, fh5Var.s);
                    break;
                }
                break;
        }
    }
}
