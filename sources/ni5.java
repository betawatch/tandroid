// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ni5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ oi5 c;

    public /* synthetic */ ni5(oi5 oi5Var, boolean z, byte b) {
        this.a = b;
        this.c = oi5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        boolean z = this.b;
        oi5 oi5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                oi5Var.x = f;
                oi5Var.e.setTranslationY(f * ol.M(48.0f));
                oi5Var.e.setPadding(0, 0, 0, (int) (oi5Var.x * ol.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                oi5Var.F = f;
                oi5Var.n.setScaleX(ol.S1(0.95f, 1.0f, f));
                oi5Var.n.setScaleY(ol.S1(0.95f, 1.0f, oi5Var.F));
                js1 js1Var = oi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, oi5Var.F));
                    oi5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, oi5Var.F));
                }
                oi5Var.h.setAlpha(oi5Var.F);
                if (!z) {
                    oi5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
