// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p79 extends AnimatorListenerAdapter {
    public final /* synthetic */ o79 a;
    public final /* synthetic */ q79 b;

    public p79(q79 q79Var, o79 o79Var) {
        this.b = q79Var;
        this.a = o79Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o79 o79Var = this.a;
        o79Var.setLayerType(0, null);
        this.b.d.removeView(o79Var);
    }
}
