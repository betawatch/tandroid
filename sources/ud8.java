// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ud8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ef8 c;

    public /* synthetic */ ud8(ef8 ef8Var, boolean z, byte b) {
        this.a = b;
        this.c = ef8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ef8 ef8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ef8Var.S2.setVisibility(8);
                    ef8Var.S2.k();
                    break;
                }
                break;
            default:
                zjb zjbVar = ef8Var.d0;
                b6 b6Var = ef8Var.W;
                ImageView imageView = ef8Var.V;
                ImageView imageView2 = ef8Var.U;
                bf8 bf8Var = ef8Var.P0;
                ef8Var.E3 = z ? 1.0f : 0.0f;
                bf8Var.setTranslationY((-bm.M(8.0f)) * ef8Var.E3);
                bf8Var.setAlpha(1.0f - ef8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * ef8Var.E3);
                imageView2.setAlpha(1.0f - ef8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * ef8Var.E3);
                imageView.setAlpha(1.0f - ef8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * ef8Var.E3);
                b6Var.setAlpha((1.0f - ef8Var.E3) * ef8Var.F2);
                fe8 fe8Var = ef8Var.x1;
                if (fe8Var != null) {
                    fe8Var.setTranslationY(bm.M(8.0f) * ef8Var.E3);
                    ef8Var.x1.setAlpha(1.0f - ef8Var.E3);
                }
                if (zjbVar != null) {
                    zjbVar.setTranslationY((-bm.M(8.0f)) * ef8Var.E3);
                    zjbVar.setAlpha(1.0f - ef8Var.E3);
                }
                ef8Var.l0.setAlpha(1.0f - ef8Var.E3);
                af8 af8Var = ef8Var.r1;
                float f = af8Var != null ? ((emb) af8Var).d.W : 0.0f;
                hideInterfaceAlpha = ef8Var.getHideInterfaceAlpha();
                fe8 fe8Var2 = ef8Var.e0;
                if (fe8Var2 != null) {
                    fe8Var2.setAlpha((1.0f - ef8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ef8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ef8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                fe8 fe8Var3 = ef8Var.q0;
                if (fe8Var3 != null) {
                    fe8Var3.setAlpha((1.0f - ef8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.setAlpha(1.0f - ef8Var.E3);
                    ef8Var.invalidate();
                }
                ef8Var.D0.invalidate();
                break;
        }
    }
}
