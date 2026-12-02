// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ m42 b;

    public l42(m42 m42Var) {
        this.b = m42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                ((o42) m42Var.d).V.e();
                break;
            default:
                rm4 rm4Var = m42Var.b;
                rm4Var.setAlpha(1.0f);
                kc9.w0(rm4Var);
                ((o42) m42Var.d).Y.K.removeView(rm4Var);
                break;
        }
    }

    public l42(m42 m42Var, kc9 kc9Var) {
        this.b = m42Var;
    }
}
