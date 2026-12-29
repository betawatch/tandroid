// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh5 b;

    public /* synthetic */ lh5(nh5 nh5Var, byte b) {
        this.a = b;
        this.b = nh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                nh5Var.I = false;
                nh5Var.invalidate();
                break;
            case 1:
                mh5 mh5Var = nh5Var.e0;
                float f = nh5Var.c0 ? 0.0f : 1.0f;
                nh5Var.d0 = f;
                mh5Var.setAlpha(f);
                mh5Var.setVisibility(nh5Var.c0 ? 8 : 0);
                nh5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                nh5Var.K0 = null;
                jh5 jh5Var = nh5Var.a;
                jh5Var.setRotationY(0.0f);
                if (!nh5Var.L0) {
                    jh5Var.d.a();
                    break;
                }
                break;
            case 3:
                nh5Var.I = false;
                break;
            default:
                nh5Var.I = false;
                break;
        }
    }
}
