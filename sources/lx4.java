// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lx4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox4 b;

    public /* synthetic */ lx4(ox4 ox4Var, byte b) {
        this.a = b;
        this.b = ox4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ox4 ox4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                break;
        }
    }
}
