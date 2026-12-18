// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tsb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    public /* synthetic */ tsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.n2 = null;
                qtbVar.r.setTranslationY(0.0f);
                qtbVar.r.b(0.0f);
                break;
            case 1:
                qtbVar.n.removeView(qtbVar.Q0);
                qtbVar.Q0 = null;
                qtbVar.r2 = null;
                qtbVar.t2 = null;
                qtbVar.g1.P.b(qtbVar.j0 != 1);
                break;
            default:
                btb btbVar = qtbVar.H2;
                if (btbVar != null) {
                    if (btbVar.getParent() != null) {
                        ((ViewGroup) qtbVar.H2.getParent()).removeView(qtbVar.H2);
                    }
                    qtbVar.H2 = null;
                }
                qtbVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
