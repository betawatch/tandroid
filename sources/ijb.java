// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ijb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ ijb(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.k2 = null;
                gkbVar.r.setTranslationY(0.0f);
                gkbVar.r.b(0.0f);
                break;
            case 1:
                gkbVar.n.removeView(gkbVar.N0);
                gkbVar.N0 = null;
                gkbVar.o2 = null;
                gkbVar.q2 = null;
                gkbVar.d1.M.b(gkbVar.g0 != 1);
                break;
            default:
                qjb qjbVar = gkbVar.E2;
                if (qjbVar != null) {
                    if (qjbVar.getParent() != null) {
                        ((ViewGroup) gkbVar.E2.getParent()).removeView(gkbVar.E2);
                    }
                    gkbVar.E2 = null;
                }
                gkbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
