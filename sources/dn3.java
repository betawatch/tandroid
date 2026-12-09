// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig9 b;
    public final /* synthetic */ yh3 c;
    public final /* synthetic */ ak3 d;

    public /* synthetic */ dn3(ak3 ak3Var, ig9 ig9Var, yh3 yh3Var, byte b) {
        this.a = b;
        this.d = ak3Var;
        this.b = ig9Var;
        this.c = yh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ig9 ig9Var = this.b;
        ak3 ak3Var = this.d;
        yh3 yh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yh3Var.setClipProgress(0.0f);
                yh3Var.setElevation(0.0f);
                ak3Var.d(ig9Var);
                ak3Var.x.remove(ig9Var);
                ak3Var.A();
                break;
            default:
                animator.removeAllListeners();
                yh3Var.setClipProgress(0.0f);
                yh3Var.setElevation(0.0f);
                ak3Var.d(ig9Var);
                ak3Var.x.remove(ig9Var);
                ak3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ak3 ak3Var = this.d;
        switch (b) {
            case 0:
                ak3Var.y();
                break;
            default:
                ak3Var.y();
                break;
        }
    }
}
