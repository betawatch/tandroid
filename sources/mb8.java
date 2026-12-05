// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wc8 c;

    public /* synthetic */ mb8(wc8 wc8Var, boolean z, byte b) {
        this.a = b;
        this.c = wc8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        wc8 wc8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    wc8Var.l3.setVisibility(8);
                    wc8Var.l3.k();
                    break;
                }
                break;
            default:
                ghb ghbVar = wc8Var.w0;
                b6 b6Var = wc8Var.s0;
                ImageView imageView = wc8Var.r0;
                ImageView imageView2 = wc8Var.q0;
                tc8 tc8Var = wc8Var.i1;
                wc8Var.X3 = z ? 1.0f : 0.0f;
                tc8Var.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                tc8Var.setAlpha(1.0f - wc8Var.X3);
                imageView2.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                imageView2.setAlpha(1.0f - wc8Var.X3);
                imageView.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                imageView.setAlpha(1.0f - wc8Var.X3);
                b6Var.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                b6Var.setAlpha((1.0f - wc8Var.X3) * wc8Var.Y2);
                xb8 xb8Var = wc8Var.Q1;
                if (xb8Var != null) {
                    xb8Var.setTranslationY(pl.M(8.0f) * wc8Var.X3);
                    wc8Var.Q1.setAlpha(1.0f - wc8Var.X3);
                }
                if (ghbVar != null) {
                    ghbVar.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                    ghbVar.setAlpha(1.0f - wc8Var.X3);
                }
                wc8Var.E0.setAlpha(1.0f - wc8Var.X3);
                sc8 sc8Var = wc8Var.K1;
                float f = sc8Var != null ? ((ljb) sc8Var).d.W : 0.0f;
                hideInterfaceAlpha = wc8Var.getHideInterfaceAlpha();
                xb8 xb8Var2 = wc8Var.x0;
                if (xb8Var2 != null) {
                    xb8Var2.setAlpha((1.0f - wc8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = wc8Var.H0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - wc8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                xb8 xb8Var3 = wc8Var.J0;
                if (xb8Var3 != null) {
                    xb8Var3.setAlpha((1.0f - wc8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.setAlpha(1.0f - wc8Var.X3);
                    wc8Var.invalidate();
                }
                wc8Var.W0.invalidate();
                break;
        }
    }
}
