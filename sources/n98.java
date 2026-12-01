// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class n98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ya8 c;

    public /* synthetic */ n98(ya8 ya8Var, boolean z, byte b) {
        this.a = b;
        this.c = ya8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ya8 ya8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ya8Var.h3.setVisibility(8);
                    ya8Var.h3.k();
                    break;
                }
                break;
            default:
                afb afbVar = ya8Var.s0;
                b6 b6Var = ya8Var.o0;
                ImageView imageView = ya8Var.n0;
                ImageView imageView2 = ya8Var.m0;
                va8 va8Var = ya8Var.e1;
                ya8Var.T3 = z ? 1.0f : 0.0f;
                va8Var.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                va8Var.setAlpha(1.0f - ya8Var.T3);
                imageView2.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                imageView2.setAlpha(1.0f - ya8Var.T3);
                imageView.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                imageView.setAlpha(1.0f - ya8Var.T3);
                b6Var.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                b6Var.setAlpha((1.0f - ya8Var.T3) * ya8Var.U2);
                y98 y98Var = ya8Var.M1;
                if (y98Var != null) {
                    y98Var.setTranslationY(gl.M(8.0f) * ya8Var.T3);
                    ya8Var.M1.setAlpha(1.0f - ya8Var.T3);
                }
                if (afbVar != null) {
                    afbVar.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                    afbVar.setAlpha(1.0f - ya8Var.T3);
                }
                ya8Var.A0.setAlpha(1.0f - ya8Var.T3);
                ta8 ta8Var = ya8Var.G1;
                float f = ta8Var != null ? ((fhb) ta8Var).d.W : 0.0f;
                hideInterfaceAlpha = ya8Var.getHideInterfaceAlpha();
                y98 y98Var2 = ya8Var.t0;
                if (y98Var2 != null) {
                    y98Var2.setAlpha((1.0f - ya8Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ya8Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ya8Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                y98 y98Var3 = ya8Var.F0;
                if (y98Var3 != null) {
                    y98Var3.setAlpha((1.0f - ya8Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.setAlpha(1.0f - ya8Var.T3);
                    ya8Var.invalidate();
                }
                ya8Var.S0.invalidate();
                break;
        }
    }
}
