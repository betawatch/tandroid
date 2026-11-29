// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o56 b;
    public final /* synthetic */ p56 c;

    public /* synthetic */ n56(p56 p56Var, o56 o56Var, byte b) {
        this.a = b;
        this.c = p56Var;
        this.b = o56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p56 p56Var = this.c;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                o56Var.f = null;
                p56Var.a();
                break;
            default:
                o56Var.f = null;
                p56Var.a();
                break;
        }
    }
}
