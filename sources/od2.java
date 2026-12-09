// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class od2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd2 b;

    public /* synthetic */ od2(vd2 vd2Var, byte b) {
        this.a = b;
        this.b = vd2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                vd2Var.S5.O0 = true;
                vd2Var.invalidate();
                break;
            default:
                vd2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
