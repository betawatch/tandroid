// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qm5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um5 b;

    public /* synthetic */ qm5(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                um5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um5Var.i();
                sm5 sm5Var = um5Var.a;
                if (sm5Var.getParent() != null) {
                    um5Var.n.updateViewLayout(sm5Var, um5Var.s);
                    break;
                }
                break;
            default:
                um5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5 sm5Var2 = um5Var.a;
                if (sm5Var2.getParent() != null) {
                    um5Var.n.updateViewLayout(sm5Var2, um5Var.s);
                    break;
                }
                break;
        }
    }
}
