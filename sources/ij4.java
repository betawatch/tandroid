// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ij4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public ij4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((tj4) z42Var.d).m0.e();
                break;
            default:
                kn4 kn4Var = z42Var.b;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                ((tj4) z42Var.d).b.removeView(kn4Var);
                break;
        }
    }

    public ij4(z42 z42Var, zc9 zc9Var) {
        this.b = z42Var;
    }
}
