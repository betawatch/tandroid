// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class nkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkb b;

    public /* synthetic */ nkb(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ukb ukbVar = dkbVar.b;
                fm9 fm9Var = ukbVar.u1;
                if (fm9Var != null) {
                    fm9Var.b();
                    ukbVar.w.removeView(ukbVar.u1);
                }
                ukbVar.u1 = null;
                ukbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                fm9 fm9Var2 = dkbVar.b.u1;
                if (fm9Var2 != null) {
                    fm9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
