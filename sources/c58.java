// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;

    public /* synthetic */ c58(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.C1 = 0.0f;
                o58Var.A1.setAlpha(1.0f);
                o58Var.A1.setVisibility(8);
                o58Var.A1.k();
                break;
            case 1:
                o58Var.U1.setTranslationY(0.0f);
                break;
            default:
                o58Var.X1 = false;
                o58Var.U1.setTranslationY(0.0f);
                o58Var.n0();
                break;
        }
    }
}
