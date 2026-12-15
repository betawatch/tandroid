// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dl5 c;

    public /* synthetic */ cl5(dl5 dl5Var, boolean z, byte b) {
        this.a = b;
        this.c = dl5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        dl5 dl5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                dl5Var.x = f;
                dl5Var.e.setTranslationY(f * bm.M(48.0f));
                dl5Var.e.setPadding(0, 0, 0, (int) (dl5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                dl5Var.F = f;
                dl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                dl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, dl5Var.F));
                ss1 ss1Var = dl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, dl5Var.F));
                    dl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, dl5Var.F));
                }
                dl5Var.h.setAlpha(dl5Var.F);
                if (!z) {
                    dl5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
