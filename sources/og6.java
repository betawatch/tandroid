// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class og6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;
    public final /* synthetic */ qg6 c;

    public /* synthetic */ og6(qg6 qg6Var, pg6 pg6Var, byte b) {
        this.a = b;
        this.c = qg6Var;
        this.b = pg6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qg6 qg6Var = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.f = null;
                qg6Var.a();
                break;
            default:
                pg6Var.f = null;
                qg6Var.a();
                break;
        }
    }
}
