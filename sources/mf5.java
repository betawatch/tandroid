// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh5 b;
    public final /* synthetic */ og5 c;

    public /* synthetic */ mf5(og5 og5Var, nh5 nh5Var, byte b) {
        this.a = b;
        this.c = og5Var;
        this.b = nh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        og5 og5Var = this.c;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                if (nh5Var.getParent() != null) {
                    og5Var.b.removeView(nh5Var);
                    break;
                }
                break;
            default:
                if (nh5Var.getParent() != null) {
                    og5Var.b.removeView(nh5Var);
                    break;
                }
                break;
        }
    }
}
