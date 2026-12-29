// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iy4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly4 b;

    public /* synthetic */ iy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                break;
        }
    }
}
