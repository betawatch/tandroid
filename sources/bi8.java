// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci8 b;

    public /* synthetic */ bi8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ci8Var.a.n.setVisibility(8);
                break;
            default:
                ci8Var.a.h.setVisibility(8);
                break;
        }
    }
}
