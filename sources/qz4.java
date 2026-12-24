// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qz4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ qz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                j38.f(rz4Var.r.a).j(rz4Var.f);
                rz4Var.requestLayout();
                break;
            default:
                rz4Var.d = null;
                rz4Var.a = null;
                rz4Var.b = false;
                break;
        }
    }
}
