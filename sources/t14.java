// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t14 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w34 c;

    public /* synthetic */ t14(w34 w34Var, boolean z, byte b) {
        this.a = b;
        this.c = w34Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w34 w34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w34Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    w34Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
