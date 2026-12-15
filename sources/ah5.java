// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ah5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh5 b;

    public /* synthetic */ ah5(fh5 fh5Var, byte b) {
        this.a = b;
        this.b = fh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                fh5Var.b.setVisibility(8);
                fh5Var.F = false;
                fh5Var.G = 0.0f;
                break;
            default:
                fh5Var.e.setVisibility(8);
                break;
        }
    }
}
