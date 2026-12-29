// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ji8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li8 b;

    public /* synthetic */ ji8(li8 li8Var, byte b) {
        this.a = b;
        this.b = li8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        li8 li8Var = this.b;
        switch (b) {
            case 0:
                li8Var.s = null;
                break;
            default:
                li8Var.w = null;
                break;
        }
    }
}
