// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;

    public /* synthetic */ h58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.K = null;
                i58Var.f.f(new o28(this, (byte) 1));
                break;
            default:
                i58Var.f.f(new o28(this, (byte) 2));
                break;
        }
    }
}
