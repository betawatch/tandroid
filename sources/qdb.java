// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class qdb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ qdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.n2 = null;
                nebVar.r.setTranslationY(0.0f);
                nebVar.r.b(0.0f);
                break;
            case 1:
                nebVar.n.removeView(nebVar.Q0);
                nebVar.Q0 = null;
                nebVar.r2 = null;
                nebVar.t2 = null;
                nebVar.g1.P.b(nebVar.j0 != 1);
                break;
            default:
                ydb ydbVar = nebVar.H2;
                if (ydbVar != null) {
                    if (ydbVar.getParent() != null) {
                        ((ViewGroup) nebVar.H2.getParent()).removeView(nebVar.H2);
                    }
                    nebVar.H2 = null;
                }
                nebVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
