// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fh3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;

    public /* synthetic */ fh3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = 1.0f;
                mh3Var.Z3 = null;
                mh3Var.a4 = null;
                mh3Var.b4 = null;
                mh3Var.invalidate();
                break;
            case 1:
                mh3Var.X3 = 1.0f;
                mh3Var.invalidate();
                break;
            default:
                int i = (mh3Var.T2 ? 1 : 0) + (mh3Var.R2 ? 2 : 0) + (mh3Var.S2 ? 4 : 0);
                int i2 = mh3Var.w4;
                if (i2 != i) {
                    mh3Var.J(i2, i);
                } else {
                    mh3Var.A4 = false;
                    mh3Var.y4 = i2;
                }
                mh3Var.invalidate();
                break;
        }
    }
}
