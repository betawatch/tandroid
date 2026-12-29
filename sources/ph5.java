// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ph5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th5 b;

    public /* synthetic */ ph5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.b.setVisibility(8);
                th5Var.I = false;
                th5Var.J = 0.0f;
                break;
            default:
                th5Var.e.setVisibility(8);
                break;
        }
    }
}
