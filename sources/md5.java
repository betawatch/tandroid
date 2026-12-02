// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class md5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ md5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.b.setVisibility(8);
                rd5Var.F = false;
                rd5Var.G = 0.0f;
                break;
            default:
                rd5Var.e.setVisibility(8);
                break;
        }
    }
}
