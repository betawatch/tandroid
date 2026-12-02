// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rs4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss4 b;

    public /* synthetic */ rs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                or7.f(ss4Var.r.a).j(ss4Var.f);
                ss4Var.requestLayout();
                break;
            default:
                ss4Var.d = null;
                ss4Var.a = null;
                ss4Var.b = false;
                break;
        }
    }
}
