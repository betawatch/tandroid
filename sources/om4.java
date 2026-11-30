// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class om4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um4 b;

    public /* synthetic */ om4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                um4Var.a.c(false, true);
                break;
            default:
                um4Var.y = null;
                break;
        }
    }
}
