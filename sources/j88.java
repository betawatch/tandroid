// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class j88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ t98 c;

    public /* synthetic */ j88(t98 t98Var, boolean z, byte b) {
        this.a = b;
        this.c = t98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        t98 t98Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    t98Var.h3.setVisibility(8);
                    t98Var.h3.k();
                    break;
                }
                break;
            default:
                vdb vdbVar = t98Var.s0;
                b6 b6Var = t98Var.o0;
                ImageView imageView = t98Var.n0;
                ImageView imageView2 = t98Var.m0;
                q98 q98Var = t98Var.e1;
                t98Var.T3 = z ? 1.0f : 0.0f;
                q98Var.setTranslationY((-hl.M(8.0f)) * t98Var.T3);
                q98Var.setAlpha(1.0f - t98Var.T3);
                imageView2.setTranslationY((-hl.M(8.0f)) * t98Var.T3);
                imageView2.setAlpha(1.0f - t98Var.T3);
                imageView.setTranslationY((-hl.M(8.0f)) * t98Var.T3);
                imageView.setAlpha(1.0f - t98Var.T3);
                b6Var.setTranslationY((-hl.M(8.0f)) * t98Var.T3);
                b6Var.setAlpha((1.0f - t98Var.T3) * t98Var.U2);
                u88 u88Var = t98Var.M1;
                if (u88Var != null) {
                    u88Var.setTranslationY(hl.M(8.0f) * t98Var.T3);
                    t98Var.M1.setAlpha(1.0f - t98Var.T3);
                }
                if (vdbVar != null) {
                    vdbVar.setTranslationY((-hl.M(8.0f)) * t98Var.T3);
                    vdbVar.setAlpha(1.0f - t98Var.T3);
                }
                t98Var.A0.setAlpha(1.0f - t98Var.T3);
                p98 p98Var = t98Var.G1;
                float f = p98Var != null ? ((agb) p98Var).d.W : 0.0f;
                hideInterfaceAlpha = t98Var.getHideInterfaceAlpha();
                u88 u88Var2 = t98Var.t0;
                if (u88Var2 != null) {
                    u88Var2.setAlpha((1.0f - t98Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = t98Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - t98Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                u88 u88Var3 = t98Var.F0;
                if (u88Var3 != null) {
                    u88Var3.setAlpha((1.0f - t98Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                m88 m88Var = t98Var.R1;
                if (m88Var != null) {
                    m88Var.setAlpha(1.0f - t98Var.T3);
                    t98Var.invalidate();
                }
                t98Var.S0.invalidate();
                break;
        }
    }
}
