// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gg9 extends AnimatorListenerAdapter {
    public final /* synthetic */ fg9 a;
    public final /* synthetic */ hg9 b;

    public gg9(hg9 hg9Var, fg9 fg9Var) {
        this.b = hg9Var;
        this.a = fg9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fg9 fg9Var = this.a;
        fg9Var.setLayerType(0, null);
        this.b.d.removeView(fg9Var);
    }
}
