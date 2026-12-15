// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qe5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg5 b;
    public final /* synthetic */ xf5 c;

    public /* synthetic */ qe5(xf5 xf5Var, yg5 yg5Var, byte b) {
        this.a = b;
        this.c = xf5Var;
        this.b = yg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xf5 xf5Var = this.c;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                if (yg5Var.getParent() != null) {
                    xf5Var.b.removeView(yg5Var);
                    break;
                }
                break;
            default:
                if (yg5Var.getParent() != null) {
                    xf5Var.b.removeView(yg5Var);
                    break;
                }
                break;
        }
    }
}
