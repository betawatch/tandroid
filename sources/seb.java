// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class seb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ seb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.k2 = null;
                qfbVar.r.setTranslationY(0.0f);
                qfbVar.r.b(0.0f);
                break;
            case 1:
                qfbVar.n.removeView(qfbVar.N0);
                qfbVar.N0 = null;
                qfbVar.o2 = null;
                qfbVar.q2 = null;
                qfbVar.d1.M.b(qfbVar.g0 != 1);
                break;
            default:
                afb afbVar = qfbVar.E2;
                if (afbVar != null) {
                    if (afbVar.getParent() != null) {
                        ((ViewGroup) qfbVar.E2.getParent()).removeView(qfbVar.E2);
                    }
                    qfbVar.E2 = null;
                }
                qfbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
