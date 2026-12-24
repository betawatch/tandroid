// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ao8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo8 b;

    public /* synthetic */ ao8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                bo8Var.a.n.setVisibility(8);
                break;
            default:
                bo8Var.a.h.setVisibility(8);
                break;
        }
    }
}
