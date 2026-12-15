// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gl5 c;

    public /* synthetic */ fl5(gl5 gl5Var, boolean z, byte b) {
        this.a = b;
        this.c = gl5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        boolean z = this.b;
        gl5 gl5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                gl5Var.x = f;
                gl5Var.e.setTranslationY(f * bm.M(48.0f));
                gl5Var.e.setPadding(0, 0, 0, (int) (gl5Var.x * bm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                gl5Var.F = f;
                gl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                gl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, gl5Var.F));
                ss1 ss1Var = gl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, gl5Var.F));
                    gl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, gl5Var.F));
                }
                gl5Var.h.setAlpha(gl5Var.F);
                if (!z) {
                    gl5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
