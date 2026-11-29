// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q14 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ t34 c;

    public /* synthetic */ q14(t34 t34Var, boolean z, byte b) {
        this.a = b;
        this.c = t34Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t34 t34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t34Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    t34Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
