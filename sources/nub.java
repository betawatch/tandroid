// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;

    public /* synthetic */ nub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.n2 = null;
                lvbVar.r.setTranslationY(0.0f);
                lvbVar.r.b(0.0f);
                break;
            case 1:
                lvbVar.n.removeView(lvbVar.Q0);
                lvbVar.Q0 = null;
                lvbVar.r2 = null;
                lvbVar.t2 = null;
                lvbVar.g1.P.b(lvbVar.j0 != 1);
                break;
            default:
                wub wubVar = lvbVar.H2;
                if (wubVar != null) {
                    if (wubVar.getParent() != null) {
                        ((ViewGroup) lvbVar.H2.getParent()).removeView(lvbVar.H2);
                    }
                    lvbVar.H2 = null;
                }
                lvbVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
