// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su4 b;

    public /* synthetic */ nu4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                su4Var.a.c(false, true);
                break;
            default:
                su4Var.z = null;
                break;
        }
    }
}
