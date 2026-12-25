// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m40 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ m40(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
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
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.e2 = false;
                break;
            case 1:
                a50Var.a2.setVisibility(4);
                a50Var.b2.setImageBitmap(null);
                a50Var.e2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
