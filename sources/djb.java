// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class djb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ djb(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.k2 = null;
                bkbVar.r.setTranslationY(0.0f);
                bkbVar.r.b(0.0f);
                break;
            case 1:
                bkbVar.n.removeView(bkbVar.N0);
                bkbVar.N0 = null;
                bkbVar.o2 = null;
                bkbVar.q2 = null;
                bkbVar.d1.M.b(bkbVar.g0 != 1);
                break;
            default:
                ljb ljbVar = bkbVar.E2;
                if (ljbVar != null) {
                    if (ljbVar.getParent() != null) {
                        ((ViewGroup) bkbVar.E2.getParent()).removeView(bkbVar.E2);
                    }
                    bkbVar.E2 = null;
                }
                bkbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
