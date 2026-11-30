// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ga8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia8 b;

    public /* synthetic */ ga8(ia8 ia8Var, byte b) {
        this.a = b;
        this.b = ia8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ia8 ia8Var = this.b;
        switch (b) {
            case 0:
                ia8Var.s = null;
                break;
            default:
                ia8Var.w = null;
                break;
        }
    }
}
