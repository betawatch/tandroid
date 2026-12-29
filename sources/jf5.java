// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og5 b;

    public /* synthetic */ jf5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.P2 = null;
                break;
            case 1:
                og5Var.N1.setVisibility(4);
                og5Var.O1.setVisibility(4);
                og5Var.M1.setVisibility(4);
                break;
            default:
                og5Var.Z1 = null;
                break;
        }
    }
}
