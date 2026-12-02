// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd5 b;
    public final /* synthetic */ jc5 c;

    public /* synthetic */ bb5(jc5 jc5Var, kd5 kd5Var, byte b) {
        this.a = b;
        this.c = jc5Var;
        this.b = kd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.c;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    break;
                }
                break;
            default:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    break;
                }
                break;
        }
    }
}
