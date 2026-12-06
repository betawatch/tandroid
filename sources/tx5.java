// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tx5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux5 b;

    public /* synthetic */ tx5(ux5 ux5Var, byte b) {
        this.a = b;
        this.b = ux5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ux5 ux5Var = this.b;
        switch (b) {
            case 0:
                ux5Var.e.T1 = null;
                ux5Var.requestLayout();
                break;
            default:
                ux5Var.e.T1 = null;
                ux5Var.a = false;
                break;
        }
    }
}
