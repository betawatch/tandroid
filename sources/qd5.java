// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf5 b;
    public final /* synthetic */ xe5 c;

    public /* synthetic */ qd5(xe5 xe5Var, yf5 yf5Var, byte b) {
        this.a = b;
        this.c = xe5Var;
        this.b = yf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xe5 xe5Var = this.c;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                if (yf5Var.getParent() != null) {
                    xe5Var.b.removeView(yf5Var);
                    break;
                }
                break;
            default:
                if (yf5Var.getParent() != null) {
                    xe5Var.b.removeView(yf5Var);
                    break;
                }
                break;
        }
    }
}
