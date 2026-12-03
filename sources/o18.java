// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
