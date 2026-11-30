// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ldb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ ldb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.k2 = null;
                jebVar.r.setTranslationY(0.0f);
                jebVar.r.b(0.0f);
                break;
            case 1:
                jebVar.n.removeView(jebVar.N0);
                jebVar.N0 = null;
                jebVar.o2 = null;
                jebVar.q2 = null;
                jebVar.d1.M.b(jebVar.g0 != 1);
                break;
            default:
                tdb tdbVar = jebVar.D2;
                if (tdbVar != null) {
                    if (tdbVar.getParent() != null) {
                        ((ViewGroup) jebVar.D2.getParent()).removeView(jebVar.D2);
                    }
                    jebVar.D2 = null;
                }
                jebVar.F2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
