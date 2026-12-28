// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjb b;

    public /* synthetic */ jkb(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zjb zjbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qkb qkbVar = zjbVar.b;
                tm9 tm9Var = qkbVar.x1;
                if (tm9Var != null) {
                    tm9Var.b();
                    qkbVar.w.removeView(qkbVar.x1);
                }
                qkbVar.x1 = null;
                qkbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                tm9 tm9Var2 = zjbVar.b.x1;
                if (tm9Var2 != null) {
                    tm9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
