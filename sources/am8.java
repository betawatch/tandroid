// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class am8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jn8 c;

    public /* synthetic */ am8(jn8 jn8Var, boolean z, byte b) {
        this.a = b;
        this.c = jn8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        jn8 jn8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    jn8Var.V2.setVisibility(8);
                    jn8Var.V2.k();
                    break;
                }
                break;
            default:
                xtb xtbVar = jn8Var.g0;
                b6 b6Var = jn8Var.c0;
                ImageView imageView = jn8Var.b0;
                ImageView imageView2 = jn8Var.a0;
                gn8 gn8Var = jn8Var.S0;
                jn8Var.H3 = z ? 1.0f : 0.0f;
                gn8Var.setTranslationY((-cn.M(8.0f)) * jn8Var.H3);
                gn8Var.setAlpha(1.0f - jn8Var.H3);
                imageView2.setTranslationY((-cn.M(8.0f)) * jn8Var.H3);
                imageView2.setAlpha(1.0f - jn8Var.H3);
                imageView.setTranslationY((-cn.M(8.0f)) * jn8Var.H3);
                imageView.setAlpha(1.0f - jn8Var.H3);
                b6Var.setTranslationY((-cn.M(8.0f)) * jn8Var.H3);
                b6Var.setAlpha((1.0f - jn8Var.H3) * jn8Var.I2);
                lm8 lm8Var = jn8Var.A1;
                if (lm8Var != null) {
                    lm8Var.setTranslationY(cn.M(8.0f) * jn8Var.H3);
                    jn8Var.A1.setAlpha(1.0f - jn8Var.H3);
                }
                if (xtbVar != null) {
                    xtbVar.setTranslationY((-cn.M(8.0f)) * jn8Var.H3);
                    xtbVar.setAlpha(1.0f - jn8Var.H3);
                }
                jn8Var.o0.setAlpha(1.0f - jn8Var.H3);
                fn8 fn8Var = jn8Var.u1;
                float f = fn8Var != null ? ((cwb) fn8Var).d.Z : 0.0f;
                hideInterfaceAlpha = jn8Var.getHideInterfaceAlpha();
                lm8 lm8Var2 = jn8Var.h0;
                if (lm8Var2 != null) {
                    lm8Var2.setAlpha((1.0f - jn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = jn8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - jn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                lm8 lm8Var3 = jn8Var.t0;
                if (lm8Var3 != null) {
                    lm8Var3.setAlpha((1.0f - jn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.setAlpha(1.0f - jn8Var.H3);
                    jn8Var.invalidate();
                }
                jn8Var.G0.invalidate();
                break;
        }
    }
}
