// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ij5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj5 b;

    public /* synthetic */ ij5(mj5 mj5Var, byte b) {
        this.a = b;
        this.b = mj5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mj5 mj5Var = this.b;
        switch (b) {
            case 0:
                mj5Var.d = null;
                kc5 kc5Var = new kc5(this, (byte) 9);
                mj5Var.e = kc5Var;
                gl.e3(kc5Var, mj5Var.w);
                break;
            default:
                mj5Var.setVisibility(4);
                mj5Var.c = null;
                mj5Var.d = null;
                break;
        }
    }
}
