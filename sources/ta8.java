// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ta8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xb8 c;

    public /* synthetic */ ta8(xb8 xb8Var, boolean z, byte b) {
        this.a = b;
        this.c = xb8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        xb8 xb8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    xb8Var.V2.setVisibility(8);
                    xb8Var.V2.k();
                    break;
                }
                break;
            default:
                ucb ucbVar = xb8Var.g0;
                c6 c6Var = xb8Var.c0;
                ImageView imageView = xb8Var.b0;
                ImageView imageView2 = xb8Var.a0;
                ub8 ub8Var = xb8Var.S0;
                xb8Var.H3 = z ? 1.0f : 0.0f;
                ub8Var.setTranslationY((-pm.M(8.0f)) * xb8Var.H3);
                ub8Var.setAlpha(1.0f - xb8Var.H3);
                imageView2.setTranslationY((-pm.M(8.0f)) * xb8Var.H3);
                imageView2.setAlpha(1.0f - xb8Var.H3);
                imageView.setTranslationY((-pm.M(8.0f)) * xb8Var.H3);
                imageView.setAlpha(1.0f - xb8Var.H3);
                c6Var.setTranslationY((-pm.M(8.0f)) * xb8Var.H3);
                c6Var.setAlpha((1.0f - xb8Var.H3) * xb8Var.I2);
                za8 za8Var = xb8Var.A1;
                if (za8Var != null) {
                    za8Var.setTranslationY(pm.M(8.0f) * xb8Var.H3);
                    xb8Var.A1.setAlpha(1.0f - xb8Var.H3);
                }
                if (ucbVar != null) {
                    ucbVar.setTranslationY((-pm.M(8.0f)) * xb8Var.H3);
                    ucbVar.setAlpha(1.0f - xb8Var.H3);
                }
                xb8Var.o0.setAlpha(1.0f - xb8Var.H3);
                tb8 tb8Var = xb8Var.u1;
                float f = tb8Var != null ? ((web) tb8Var).d.Z : 0.0f;
                hideInterfaceAlpha = xb8Var.getHideInterfaceAlpha();
                za8 za8Var2 = xb8Var.h0;
                if (za8Var2 != null) {
                    za8Var2.setAlpha((1.0f - xb8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = xb8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - xb8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                za8 za8Var3 = xb8Var.t0;
                if (za8Var3 != null) {
                    za8Var3.setAlpha((1.0f - xb8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.setAlpha(1.0f - xb8Var.H3);
                    xb8Var.invalidate();
                }
                xb8Var.G0.invalidate();
                break;
        }
    }
}
