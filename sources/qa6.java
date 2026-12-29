// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qa6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra6 b;
    public final /* synthetic */ sa6 c;

    public /* synthetic */ qa6(sa6 sa6Var, ra6 ra6Var, byte b) {
        this.a = b;
        this.c = sa6Var;
        this.b = ra6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sa6 sa6Var = this.c;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.f = null;
                sa6Var.a();
                break;
            default:
                ra6Var.f = null;
                sa6Var.a();
                break;
        }
    }
}
