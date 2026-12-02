// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r99 b;

    public /* synthetic */ o18(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r99 r99Var = this.b;
        switch (b) {
            case 0:
                ol.C2(r99Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                r99Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                r99Var.R = null;
                r99Var.o0 = 0.0f;
                r99Var.m0 = null;
                r99Var.invalidate();
                break;
        }
    }
}
