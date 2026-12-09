// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol8 b;

    public /* synthetic */ nl8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                ol8Var.a.n.setVisibility(8);
                break;
            default:
                ol8Var.a.h.setVisibility(8);
                break;
        }
    }
}
