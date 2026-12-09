// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class md9 extends AnimatorListenerAdapter {
    public final /* synthetic */ ld9 a;
    public final /* synthetic */ nd9 b;

    public md9(nd9 nd9Var, ld9 ld9Var) {
        this.b = nd9Var;
        this.a = ld9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ld9 ld9Var = this.a;
        ld9Var.setLayerType(0, null);
        this.b.d.removeView(ld9Var);
    }
}
