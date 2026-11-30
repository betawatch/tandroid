// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qr4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr4 b;

    public /* synthetic */ qr4(rr4 rr4Var, byte b) {
        this.a = b;
        this.b = rr4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rr4 rr4Var = this.b;
        switch (b) {
            case 0:
                ep7.f(rr4Var.r.a).j(rr4Var.f);
                rr4Var.requestLayout();
                break;
            default:
                rr4Var.d = null;
                rr4Var.a = null;
                rr4Var.b = false;
                break;
        }
    }
}
