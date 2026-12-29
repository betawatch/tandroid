// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j06 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k06 b;

    public /* synthetic */ j06(k06 k06Var, byte b) {
        this.a = b;
        this.b = k06Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                k06Var.e.W1 = null;
                k06Var.requestLayout();
                break;
            default:
                k06Var.e.W1 = null;
                k06Var.a = false;
                break;
        }
    }
}
