// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class al5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ bl5 c;

    public /* synthetic */ al5(bl5 bl5Var, boolean z, byte b) {
        this.a = b;
        this.c = bl5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        bl5 bl5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                bl5Var.x = f;
                bl5Var.e.setTranslationY(f * bm.M(48.0f));
                bl5Var.e.setPadding(0, 0, 0, (int) (bl5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                bl5Var.F = f;
                bl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                bl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, bl5Var.F));
                ss1 ss1Var = bl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, bl5Var.F));
                    bl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, bl5Var.F));
                }
                bl5Var.h.setAlpha(bl5Var.F);
                if (!z) {
                    bl5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
