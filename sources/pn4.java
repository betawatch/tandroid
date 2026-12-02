// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class pn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;

    public /* synthetic */ pn4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                wn4Var.a.c(false, true);
                break;
            default:
                wn4Var.y = null;
                break;
        }
    }
}
