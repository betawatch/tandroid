// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class du4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu4 b;

    public /* synthetic */ du4(eu4 eu4Var, byte b) {
        this.a = b;
        this.b = eu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eu4 eu4Var = this.b;
        switch (b) {
            case 0:
                dv7.f(eu4Var.r.a).j(eu4Var.f);
                eu4Var.requestLayout();
                break;
            default:
                eu4Var.d = null;
                eu4Var.a = null;
                eu4Var.b = false;
                break;
        }
    }
}
