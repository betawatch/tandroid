// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lj8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj8 b;

    public /* synthetic */ lj8(mj8 mj8Var, byte b) {
        this.a = b;
        this.b = mj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mj8 mj8Var = this.b;
        switch (b) {
            case 0:
                mj8Var.h = false;
                mj8Var.a = mj8Var.c;
                mj8Var.invalidate();
                int i = mj8Var.K;
                if (i >= 0) {
                    mj8Var.b(i);
                    mj8Var.K = -1;
                    break;
                }
                break;
            default:
                mj8Var.n = false;
                mj8Var.h = false;
                mj8Var.invalidate();
                int i2 = mj8Var.K;
                if (i2 >= 0) {
                    mj8Var.b(i2);
                    mj8Var.K = -1;
                }
                mj8Var.a();
                break;
        }
    }
}
