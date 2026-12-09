// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j96 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k96 b;
    public final /* synthetic */ l96 c;

    public /* synthetic */ j96(l96 l96Var, k96 k96Var, byte b) {
        this.a = b;
        this.c = l96Var;
        this.b = k96Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l96 l96Var = this.c;
        k96 k96Var = this.b;
        switch (b) {
            case 0:
                k96Var.f = null;
                l96Var.a();
                break;
            default:
                k96Var.f = null;
                l96Var.a();
                break;
        }
    }
}
