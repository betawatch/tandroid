// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ sv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.Y = null;
                break;
            case 1:
                yv9Var.V = null;
                break;
            default:
                yv9Var.p0 = null;
                break;
        }
    }
}
