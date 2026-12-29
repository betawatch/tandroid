// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bd2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd2 b;

    public /* synthetic */ bd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                pd2Var.W5.O0 = true;
                pd2Var.invalidate();
                break;
            default:
                pd2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
