// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k06 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ k06(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.Z1.setTranslationY(0.0f);
                break;
            default:
                t06Var.c2 = false;
                t06Var.Z1.setTranslationY(0.0f);
                t06Var.j0();
                break;
        }
    }
}
