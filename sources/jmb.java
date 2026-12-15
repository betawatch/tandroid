// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ jmb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qmb qmbVar = zlbVar.b;
                nn9 nn9Var = qmbVar.u1;
                if (nn9Var != null) {
                    nn9Var.b();
                    qmbVar.w.removeView(qmbVar.u1);
                }
                qmbVar.u1 = null;
                qmbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                nn9 nn9Var2 = zlbVar.b.u1;
                if (nn9Var2 != null) {
                    nn9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
