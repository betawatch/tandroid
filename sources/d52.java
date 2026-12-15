// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d52 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e52 b;

    public d52(e52 e52Var) {
        this.b = e52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((g52) e52Var.d).V.e();
                break;
            default:
                ro4 ro4Var = e52Var.b;
                ro4Var.setAlpha(1.0f);
                sg9.w0(ro4Var);
                ((g52) e52Var.d).Y.K.removeView(ro4Var);
                break;
        }
    }

    public d52(e52 e52Var, sg9 sg9Var) {
        this.b = e52Var;
    }
}
