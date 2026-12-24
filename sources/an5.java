// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class an5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn5 b;

    public /* synthetic */ an5(fn5 fn5Var, byte b) {
        this.a = b;
        this.b = fn5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fn5 fn5Var = this.b;
        switch (b) {
            case 0:
                fn5Var.b.setVisibility(8);
                fn5Var.I = false;
                fn5Var.J = 0.0f;
                break;
            default:
                fn5Var.e.setVisibility(8);
                break;
        }
    }
}
