// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ni5 c;

    public /* synthetic */ mi5(ni5 ni5Var, boolean z, byte b) {
        this.a = b;
        this.c = ni5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        boolean z = this.b;
        ni5 ni5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                ni5Var.x = f;
                ni5Var.e.setTranslationY(f * ol.M(48.0f));
                ni5Var.e.setPadding(0, 0, 0, (int) (ni5Var.x * ol.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                ni5Var.F = f;
                ni5Var.n.setScaleX(ol.S1(0.95f, 1.0f, f));
                ni5Var.n.setScaleY(ol.S1(0.95f, 1.0f, ni5Var.F));
                js1 js1Var = ni5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, ni5Var.F));
                    ni5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, ni5Var.F));
                }
                ni5Var.h.setAlpha(ni5Var.F);
                if (!z) {
                    ni5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
