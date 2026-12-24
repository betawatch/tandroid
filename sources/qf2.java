// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qf2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ qf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.W5.O0 = true;
                eg2Var.invalidate();
                break;
            default:
                eg2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
