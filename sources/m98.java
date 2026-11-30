// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p98 b;

    public /* synthetic */ m98(p98 p98Var, byte b) {
        this.a = b;
        this.b = p98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p98 p98Var = this.b;
        switch (b) {
            case 0:
                p98Var.w1 = null;
                break;
            default:
                p98Var.x1 = null;
                break;
        }
    }
}
