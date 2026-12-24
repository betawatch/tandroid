// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e81 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f81 b;

    public /* synthetic */ e81(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                f81Var.Q = false;
                f81Var.e.t(null, false, true);
                break;
            default:
                f81Var.a0 = 1.0f;
                f81Var.invalidate();
                break;
        }
    }
}
