// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ n61(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.N = false;
                o61Var.e.t(null, false, true);
                break;
            default:
                o61Var.U = 1.0f;
                o61Var.invalidate();
                break;
        }
    }
}
