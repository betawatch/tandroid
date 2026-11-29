// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x88 c;

    public /* synthetic */ m78(x88 x88Var, boolean z, byte b) {
        this.a = b;
        this.c = x88Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        x88 x88Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    x88Var.h3.setVisibility(8);
                    x88Var.h3.k();
                    break;
                }
                break;
            default:
                xcb xcbVar = x88Var.s0;
                b6 b6Var = x88Var.o0;
                ImageView imageView = x88Var.n0;
                ImageView imageView2 = x88Var.m0;
                u88 u88Var = x88Var.e1;
                x88Var.T3 = z ? 1.0f : 0.0f;
                u88Var.setTranslationY((-hm.L(8.0f)) * x88Var.T3);
                u88Var.setAlpha(1.0f - x88Var.T3);
                imageView2.setTranslationY((-hm.L(8.0f)) * x88Var.T3);
                imageView2.setAlpha(1.0f - x88Var.T3);
                imageView.setTranslationY((-hm.L(8.0f)) * x88Var.T3);
                imageView.setAlpha(1.0f - x88Var.T3);
                b6Var.setTranslationY((-hm.L(8.0f)) * x88Var.T3);
                b6Var.setAlpha((1.0f - x88Var.T3) * x88Var.U2);
                x78 x78Var = x88Var.M1;
                if (x78Var != null) {
                    x78Var.setTranslationY(hm.L(8.0f) * x88Var.T3);
                    x88Var.M1.setAlpha(1.0f - x88Var.T3);
                }
                if (xcbVar != null) {
                    xcbVar.setTranslationY((-hm.L(8.0f)) * x88Var.T3);
                    xcbVar.setAlpha(1.0f - x88Var.T3);
                }
                x88Var.A0.setAlpha(1.0f - x88Var.T3);
                s88 s88Var = x88Var.G1;
                float f = s88Var != null ? ((cfb) s88Var).d.W : 0.0f;
                hideInterfaceAlpha = x88Var.getHideInterfaceAlpha();
                x78 x78Var2 = x88Var.t0;
                if (x78Var2 != null) {
                    x78Var2.setAlpha((1.0f - x88Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = x88Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - x88Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                x78 x78Var3 = x88Var.F0;
                if (x78Var3 != null) {
                    x78Var3.setAlpha((1.0f - x88Var.T3) * (1.0f - f) * hideInterfaceAlpha);
                }
                p78 p78Var = x88Var.R1;
                if (p78Var != null) {
                    p78Var.setAlpha(1.0f - x88Var.T3);
                    x88Var.invalidate();
                }
                x88Var.S0.invalidate();
                break;
        }
    }
}
