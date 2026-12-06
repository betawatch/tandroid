// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class mib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ mib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.k2 = null;
                kjbVar.r.setTranslationY(0.0f);
                kjbVar.r.b(0.0f);
                break;
            case 1:
                kjbVar.n.removeView(kjbVar.N0);
                kjbVar.N0 = null;
                kjbVar.o2 = null;
                kjbVar.q2 = null;
                kjbVar.d1.M.b(kjbVar.g0 != 1);
                break;
            default:
                uib uibVar = kjbVar.E2;
                if (uibVar != null) {
                    if (uibVar.getParent() != null) {
                        ((ViewGroup) kjbVar.E2.getParent()).removeView(kjbVar.E2);
                    }
                    kjbVar.E2 = null;
                }
                kjbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
