// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn8 b;

    public /* synthetic */ pn8(qn8 qn8Var, byte b) {
        this.a = b;
        this.b = qn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qn8 qn8Var = this.b;
        switch (b) {
            case 0:
                qn8Var.a.n.setVisibility(8);
                break;
            default:
                qn8Var.a.h.setVisibility(8);
                break;
        }
    }
}
