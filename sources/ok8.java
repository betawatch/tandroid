// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ok8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xl8 c;

    public /* synthetic */ ok8(xl8 xl8Var, boolean z, byte b) {
        this.a = b;
        this.c = xl8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        xl8 xl8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    xl8Var.V2.setVisibility(8);
                    xl8Var.V2.k();
                    break;
                }
                break;
            default:
                vrb vrbVar = xl8Var.g0;
                b6 b6Var = xl8Var.c0;
                ImageView imageView = xl8Var.b0;
                ImageView imageView2 = xl8Var.a0;
                ul8 ul8Var = xl8Var.S0;
                xl8Var.H3 = z ? 1.0f : 0.0f;
                ul8Var.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                ul8Var.setAlpha(1.0f - xl8Var.H3);
                imageView2.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                imageView2.setAlpha(1.0f - xl8Var.H3);
                imageView.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                imageView.setAlpha(1.0f - xl8Var.H3);
                b6Var.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                b6Var.setAlpha((1.0f - xl8Var.H3) * xl8Var.I2);
                zk8 zk8Var = xl8Var.A1;
                if (zk8Var != null) {
                    zk8Var.setTranslationY(cm.M(8.0f) * xl8Var.H3);
                    xl8Var.A1.setAlpha(1.0f - xl8Var.H3);
                }
                if (vrbVar != null) {
                    vrbVar.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                    vrbVar.setAlpha(1.0f - xl8Var.H3);
                }
                xl8Var.o0.setAlpha(1.0f - xl8Var.H3);
                tl8 tl8Var = xl8Var.u1;
                float f = tl8Var != null ? ((bub) tl8Var).d.Z : 0.0f;
                hideInterfaceAlpha = xl8Var.getHideInterfaceAlpha();
                zk8 zk8Var2 = xl8Var.h0;
                if (zk8Var2 != null) {
                    zk8Var2.setAlpha((1.0f - xl8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = xl8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - xl8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                zk8 zk8Var3 = xl8Var.t0;
                if (zk8Var3 != null) {
                    zk8Var3.setAlpha((1.0f - xl8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.setAlpha(1.0f - xl8Var.H3);
                    xl8Var.invalidate();
                }
                xl8Var.G0.invalidate();
                break;
        }
    }
}
