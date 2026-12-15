// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7 b;

    public /* synthetic */ g7(t7 t7Var, byte b) {
        this.a = b;
        this.b = t7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                t7Var.s.setVisibility(4);
                t7Var.w = null;
                break;
            default:
                t7Var.w = null;
                break;
        }
    }
}
