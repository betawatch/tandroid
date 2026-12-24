// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dp8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fp8 b;

    public /* synthetic */ dp8(fp8 fp8Var, byte b) {
        this.a = b;
        this.b = fp8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fp8 fp8Var = this.b;
        switch (b) {
            case 0:
                fp8Var.s = null;
                break;
            default:
                fp8Var.w = null;
                break;
        }
    }
}
