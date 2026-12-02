// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class aib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhb b;

    public /* synthetic */ aib(qhb qhbVar, byte b) {
        this.a = b;
        this.b = qhbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qhb qhbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hib hibVar = qhbVar.b;
                ck9 ck9Var = hibVar.u1;
                if (ck9Var != null) {
                    ck9Var.b();
                    hibVar.w.removeView(hibVar.u1);
                }
                hibVar.u1 = null;
                hibVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                ck9 ck9Var2 = qhbVar.b.u1;
                if (ck9Var2 != null) {
                    ck9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
