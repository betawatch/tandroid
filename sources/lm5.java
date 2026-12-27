// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm5 b;

    public /* synthetic */ lm5(nm5 nm5Var, byte b) {
        this.a = b;
        this.b = nm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nm5 nm5Var = this.b;
        switch (b) {
            case 0:
                nm5Var.I = false;
                nm5Var.invalidate();
                break;
            case 1:
                mm5 mm5Var = nm5Var.e0;
                float f = nm5Var.c0 ? 0.0f : 1.0f;
                nm5Var.d0 = f;
                mm5Var.setAlpha(f);
                mm5Var.setVisibility(nm5Var.c0 ? 8 : 0);
                nm5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                nm5Var.K0 = null;
                jm5 jm5Var = nm5Var.a;
                jm5Var.setRotationY(0.0f);
                if (!nm5Var.L0) {
                    jm5Var.d.a();
                    break;
                }
                break;
            case 3:
                nm5Var.I = false;
                break;
            default:
                nm5Var.I = false;
                break;
        }
    }
}
