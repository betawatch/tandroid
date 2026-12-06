// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class tb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dd8 c;

    public /* synthetic */ tb8(dd8 dd8Var, boolean z, byte b) {
        this.a = b;
        this.c = dd8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        dd8 dd8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    dd8Var.R2.setVisibility(8);
                    dd8Var.R2.k();
                    break;
                }
                break;
            default:
                phb phbVar = dd8Var.c0;
                b6 b6Var = dd8Var.V;
                ImageView imageView = dd8Var.U;
                ImageView imageView2 = dd8Var.T;
                ad8 ad8Var = dd8Var.O0;
                dd8Var.D3 = z ? 1.0f : 0.0f;
                ad8Var.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                ad8Var.setAlpha(1.0f - dd8Var.D3);
                imageView2.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                imageView2.setAlpha(1.0f - dd8Var.D3);
                imageView.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                imageView.setAlpha(1.0f - dd8Var.D3);
                b6Var.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                b6Var.setAlpha((1.0f - dd8Var.D3) * dd8Var.E2);
                ec8 ec8Var = dd8Var.w1;
                if (ec8Var != null) {
                    ec8Var.setTranslationY(ul.M(8.0f) * dd8Var.D3);
                    dd8Var.w1.setAlpha(1.0f - dd8Var.D3);
                }
                if (phbVar != null) {
                    phbVar.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                    phbVar.setAlpha(1.0f - dd8Var.D3);
                }
                dd8Var.k0.setAlpha(1.0f - dd8Var.D3);
                zc8 zc8Var = dd8Var.q1;
                float f = zc8Var != null ? ((ujb) zc8Var).d.W : 0.0f;
                hideInterfaceAlpha = dd8Var.getHideInterfaceAlpha();
                ec8 ec8Var2 = dd8Var.d0;
                if (ec8Var2 != null) {
                    ec8Var2.setAlpha((1.0f - dd8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = dd8Var.n0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - dd8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ec8 ec8Var3 = dd8Var.p0;
                if (ec8Var3 != null) {
                    ec8Var3.setAlpha((1.0f - dd8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.setAlpha(1.0f - dd8Var.D3);
                    dd8Var.invalidate();
                }
                dd8Var.C0.invalidate();
                break;
        }
    }
}
