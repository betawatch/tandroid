// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mg6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng6 b;
    public final /* synthetic */ og6 c;

    public /* synthetic */ mg6(og6 og6Var, ng6 ng6Var, byte b) {
        this.a = b;
        this.c = og6Var;
        this.b = ng6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        og6 og6Var = this.c;
        ng6 ng6Var = this.b;
        switch (b) {
            case 0:
                ng6Var.f = null;
                og6Var.a();
                break;
            default:
                ng6Var.f = null;
                og6Var.a();
                break;
        }
    }
}
