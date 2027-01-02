// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f98 c;

    public /* synthetic */ a88(f98 f98Var, boolean z, byte b) {
        this.a = b;
        this.c = f98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        f98 f98Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    f98Var.V2.setVisibility(8);
                    f98Var.V2.k();
                    break;
                }
                break;
            default:
                k7b k7bVar = f98Var.g0;
                c6 c6Var = f98Var.c0;
                ImageView imageView = f98Var.b0;
                ImageView imageView2 = f98Var.a0;
                c98 c98Var = f98Var.S0;
                f98Var.H3 = z ? 1.0f : 0.0f;
                c98Var.setTranslationY((-pm.M(8.0f)) * f98Var.H3);
                c98Var.setAlpha(1.0f - f98Var.H3);
                imageView2.setTranslationY((-pm.M(8.0f)) * f98Var.H3);
                imageView2.setAlpha(1.0f - f98Var.H3);
                imageView.setTranslationY((-pm.M(8.0f)) * f98Var.H3);
                imageView.setAlpha(1.0f - f98Var.H3);
                c6Var.setTranslationY((-pm.M(8.0f)) * f98Var.H3);
                c6Var.setAlpha((1.0f - f98Var.H3) * f98Var.I2);
                j88 j88Var = f98Var.A1;
                if (j88Var != null) {
                    j88Var.setTranslationY(pm.M(8.0f) * f98Var.H3);
                    f98Var.A1.setAlpha(1.0f - f98Var.H3);
                }
                if (k7bVar != null) {
                    k7bVar.setTranslationY((-pm.M(8.0f)) * f98Var.H3);
                    k7bVar.setAlpha(1.0f - f98Var.H3);
                }
                f98Var.o0.setAlpha(1.0f - f98Var.H3);
                b98 b98Var = f98Var.u1;
                float f = b98Var != null ? ((n9b) b98Var).d.Z : 0.0f;
                hideInterfaceAlpha = f98Var.getHideInterfaceAlpha();
                j88 j88Var2 = f98Var.h0;
                if (j88Var2 != null) {
                    j88Var2.setAlpha((1.0f - f98Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = f98Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - f98Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                j88 j88Var3 = f98Var.t0;
                if (j88Var3 != null) {
                    j88Var3.setAlpha((1.0f - f98Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                d88 d88Var = f98Var.F1;
                if (d88Var != null) {
                    d88Var.setAlpha(1.0f - f98Var.H3);
                    f98Var.invalidate();
                }
                f98Var.G0.invalidate();
                break;
        }
    }
}
