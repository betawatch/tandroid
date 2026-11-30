// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class cgb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sfb b;

    public /* synthetic */ cgb(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jgb jgbVar = sfbVar.b;
                ii9 ii9Var = jgbVar.u1;
                if (ii9Var != null) {
                    ii9Var.b();
                    jgbVar.w.removeView(jgbVar.u1);
                }
                jgbVar.u1 = null;
                jgbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                ii9 ii9Var2 = sfbVar.b.u1;
                if (ii9Var2 != null) {
                    ii9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
