// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u58 b;

    public /* synthetic */ i58(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.C1 = 0.0f;
                u58Var.A1.setAlpha(1.0f);
                u58Var.A1.setVisibility(8);
                u58Var.A1.k();
                break;
            case 1:
                u58Var.U1.setTranslationY(0.0f);
                break;
            default:
                u58Var.X1 = false;
                u58Var.U1.setTranslationY(0.0f);
                u58Var.n0();
                break;
        }
    }
}
