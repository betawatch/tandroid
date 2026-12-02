// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class v18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;

    public /* synthetic */ v18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.K = null;
                w18Var.f.f(new ja7(this, (byte) 23));
                break;
            default:
                w18Var.f.f(new ja7(this, (byte) 24));
                break;
        }
    }
}
