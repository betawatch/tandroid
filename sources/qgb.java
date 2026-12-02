// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class qgb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ qgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.k2 = null;
                ohbVar.r.setTranslationY(0.0f);
                ohbVar.r.b(0.0f);
                break;
            case 1:
                ohbVar.n.removeView(ohbVar.N0);
                ohbVar.N0 = null;
                ohbVar.o2 = null;
                ohbVar.q2 = null;
                ohbVar.d1.M.b(ohbVar.g0 != 1);
                break;
            default:
                ygb ygbVar = ohbVar.E2;
                if (ygbVar != null) {
                    if (ygbVar.getParent() != null) {
                        ((ViewGroup) ohbVar.E2.getParent()).removeView(ohbVar.E2);
                    }
                    ohbVar.E2 = null;
                }
                ohbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
