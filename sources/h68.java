// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;

    public /* synthetic */ h68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.K = null;
                i68Var.f.f(new su7(this, (byte) 11));
                break;
            default:
                i68Var.f.f(new su7(this, (byte) 12));
                break;
        }
    }
}
