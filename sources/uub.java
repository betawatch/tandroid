// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class uub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ uub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.n2 = null;
                svbVar.r.setTranslationY(0.0f);
                svbVar.r.b(0.0f);
                break;
            case 1:
                svbVar.n.removeView(svbVar.Q0);
                svbVar.Q0 = null;
                svbVar.r2 = null;
                svbVar.t2 = null;
                svbVar.g1.P.b(svbVar.j0 != 1);
                break;
            default:
                dvb dvbVar = svbVar.H2;
                if (dvbVar != null) {
                    if (dvbVar.getParent() != null) {
                        ((ViewGroup) svbVar.H2.getParent()).removeView(svbVar.H2);
                    }
                    svbVar.H2 = null;
                }
                svbVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
