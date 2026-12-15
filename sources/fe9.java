// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fe9 extends AnimatorListenerAdapter {
    public final /* synthetic */ ee9 a;
    public final /* synthetic */ ge9 b;

    public fe9(ge9 ge9Var, ee9 ee9Var) {
        this.b = ge9Var;
        this.a = ee9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ee9 ee9Var = this.a;
        ee9Var.setLayerType(0, null);
        this.b.d.removeView(ee9Var);
    }
}
