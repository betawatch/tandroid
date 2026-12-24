// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i66 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ i66(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                j66Var.e.W1 = null;
                j66Var.requestLayout();
                break;
            default:
                j66Var.e.W1 = null;
                j66Var.a = false;
                break;
        }
    }
}
