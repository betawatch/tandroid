// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class rd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ bf8 c;

    public /* synthetic */ rd8(bf8 bf8Var, boolean z, byte b) {
        this.a = b;
        this.c = bf8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        bf8 bf8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    bf8Var.S2.setVisibility(8);
                    bf8Var.S2.k();
                    break;
                }
                break;
            default:
                sjb sjbVar = bf8Var.d0;
                b6 b6Var = bf8Var.W;
                ImageView imageView = bf8Var.V;
                ImageView imageView2 = bf8Var.U;
                ye8 ye8Var = bf8Var.P0;
                bf8Var.E3 = z ? 1.0f : 0.0f;
                ye8Var.setTranslationY((-bm.M(8.0f)) * bf8Var.E3);
                ye8Var.setAlpha(1.0f - bf8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * bf8Var.E3);
                imageView2.setAlpha(1.0f - bf8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * bf8Var.E3);
                imageView.setAlpha(1.0f - bf8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * bf8Var.E3);
                b6Var.setAlpha((1.0f - bf8Var.E3) * bf8Var.F2);
                ce8 ce8Var = bf8Var.x1;
                if (ce8Var != null) {
                    ce8Var.setTranslationY(bm.M(8.0f) * bf8Var.E3);
                    bf8Var.x1.setAlpha(1.0f - bf8Var.E3);
                }
                if (sjbVar != null) {
                    sjbVar.setTranslationY((-bm.M(8.0f)) * bf8Var.E3);
                    sjbVar.setAlpha(1.0f - bf8Var.E3);
                }
                bf8Var.l0.setAlpha(1.0f - bf8Var.E3);
                xe8 xe8Var = bf8Var.r1;
                float f = xe8Var != null ? ((xlb) xe8Var).d.W : 0.0f;
                hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
                ce8 ce8Var2 = bf8Var.e0;
                if (ce8Var2 != null) {
                    ce8Var2.setAlpha((1.0f - bf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = bf8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - bf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ce8 ce8Var3 = bf8Var.q0;
                if (ce8Var3 != null) {
                    ce8Var3.setAlpha((1.0f - bf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ud8 ud8Var = bf8Var.C1;
                if (ud8Var != null) {
                    ud8Var.setAlpha(1.0f - bf8Var.E3);
                    bf8Var.invalidate();
                }
                bf8Var.D0.invalidate();
                break;
        }
    }
}
