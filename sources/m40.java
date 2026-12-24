// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
