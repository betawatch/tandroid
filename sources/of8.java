// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class of8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf8 b;

    public /* synthetic */ of8(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pf8 pf8Var = this.b;
        switch (b) {
            case 0:
                pf8Var.a.n.setVisibility(8);
                break;
            default:
                pf8Var.a.h.setVisibility(8);
                break;
        }
    }
}
