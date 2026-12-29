// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class emb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ emb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lmb lmbVar = ulbVar.b;
                mo9 mo9Var = lmbVar.x1;
                if (mo9Var != null) {
                    mo9Var.b();
                    lmbVar.w.removeView(lmbVar.x1);
                }
                lmbVar.x1 = null;
                lmbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                mo9 mo9Var2 = ulbVar.b.x1;
                if (mo9Var2 != null) {
                    mo9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
