// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class s66 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t66 b;
    public final /* synthetic */ u66 c;

    public /* synthetic */ s66(u66 u66Var, t66 t66Var, byte b) {
        this.a = b;
        this.c = u66Var;
        this.b = t66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u66 u66Var = this.c;
        t66 t66Var = this.b;
        switch (b) {
            case 0:
                t66Var.f = null;
                u66Var.a();
                break;
            default:
                t66Var.f = null;
                u66Var.a();
                break;
        }
    }
}
