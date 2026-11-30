// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g72 b;

    public /* synthetic */ p62(g72 g72Var, byte b) {
        this.a = b;
        this.b = g72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.F.setTranslationY(0.0f);
                break;
            case 1:
                g72Var.F.setTranslationY(0.0f);
                break;
            default:
                g72Var.g1 = false;
                g72Var.F.setTranslationY(0.0f);
                g72Var.Z();
                break;
        }
    }
}
