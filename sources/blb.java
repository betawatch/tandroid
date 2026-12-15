// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class blb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ blb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.k2 = null;
                zlbVar.r.setTranslationY(0.0f);
                zlbVar.r.b(0.0f);
                break;
            case 1:
                zlbVar.n.removeView(zlbVar.N0);
                zlbVar.N0 = null;
                zlbVar.o2 = null;
                zlbVar.q2 = null;
                zlbVar.d1.M.b(zlbVar.g0 != 1);
                break;
            default:
                jlb jlbVar = zlbVar.E2;
                if (jlbVar != null) {
                    if (jlbVar.getParent() != null) {
                        ((ViewGroup) zlbVar.E2.getParent()).removeView(zlbVar.E2);
                    }
                    zlbVar.E2 = null;
                }
                zlbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
