// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class da8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ob8 c;

    public /* synthetic */ da8(ob8 ob8Var, boolean z, byte b) {
        this.a = b;
        this.c = ob8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ob8 ob8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ob8Var.l3.setVisibility(8);
                    ob8Var.l3.k();
                    break;
                }
                break;
            default:
                tfb tfbVar = ob8Var.w0;
                b6 b6Var = ob8Var.s0;
                ImageView imageView = ob8Var.r0;
                ImageView imageView2 = ob8Var.q0;
                lb8 lb8Var = ob8Var.i1;
                ob8Var.X3 = z ? 1.0f : 0.0f;
                lb8Var.setTranslationY((-pl.M(8.0f)) * ob8Var.X3);
                lb8Var.setAlpha(1.0f - ob8Var.X3);
                imageView2.setTranslationY((-pl.M(8.0f)) * ob8Var.X3);
                imageView2.setAlpha(1.0f - ob8Var.X3);
                imageView.setTranslationY((-pl.M(8.0f)) * ob8Var.X3);
                imageView.setAlpha(1.0f - ob8Var.X3);
                b6Var.setTranslationY((-pl.M(8.0f)) * ob8Var.X3);
                b6Var.setAlpha((1.0f - ob8Var.X3) * ob8Var.Y2);
                oa8 oa8Var = ob8Var.Q1;
                if (oa8Var != null) {
                    oa8Var.setTranslationY(pl.M(8.0f) * ob8Var.X3);
                    ob8Var.Q1.setAlpha(1.0f - ob8Var.X3);
                }
                if (tfbVar != null) {
                    tfbVar.setTranslationY((-pl.M(8.0f)) * ob8Var.X3);
                    tfbVar.setAlpha(1.0f - ob8Var.X3);
                }
                ob8Var.E0.setAlpha(1.0f - ob8Var.X3);
                jb8 jb8Var = ob8Var.K1;
                float f = jb8Var != null ? ((yhb) jb8Var).d.W : 0.0f;
                hideInterfaceAlpha = ob8Var.getHideInterfaceAlpha();
                oa8 oa8Var2 = ob8Var.x0;
                if (oa8Var2 != null) {
                    oa8Var2.setAlpha((1.0f - ob8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ob8Var.H0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ob8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                oa8 oa8Var3 = ob8Var.J0;
                if (oa8Var3 != null) {
                    oa8Var3.setAlpha((1.0f - ob8Var.X3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.setAlpha(1.0f - ob8Var.X3);
                    ob8Var.invalidate();
                }
                ob8Var.W0.invalidate();
                break;
        }
    }
}
