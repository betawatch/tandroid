// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qb6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb6 b;

    public /* synthetic */ qb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                zb6Var.O1.setTranslationY(0.0f);
                break;
            default:
                zb6Var.R1 = false;
                zb6Var.O1.setTranslationY(0.0f);
                zb6Var.d0();
                break;
        }
    }
}
