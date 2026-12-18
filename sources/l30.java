// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l30 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z30 b;

    public /* synthetic */ l30(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.u2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                z30Var.e2 = false;
                break;
            case 1:
                z30Var.a2.setVisibility(4);
                z30Var.b2.setImageBitmap(null);
                z30Var.e2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
