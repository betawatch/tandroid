// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ h8b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.n2 = null;
                e9bVar.r.setTranslationY(0.0f);
                e9bVar.r.b(0.0f);
                break;
            case 1:
                e9bVar.n.removeView(e9bVar.Q0);
                e9bVar.Q0 = null;
                e9bVar.r2 = null;
                e9bVar.t2 = null;
                e9bVar.g1.P.b(e9bVar.j0 != 1);
                break;
            default:
                p8b p8bVar = e9bVar.H2;
                if (p8bVar != null) {
                    if (p8bVar.getParent() != null) {
                        ((ViewGroup) e9bVar.H2.getParent()).removeView(e9bVar.H2);
                    }
                    e9bVar.H2 = null;
                }
                e9bVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
