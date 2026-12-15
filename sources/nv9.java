// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov9 b;

    public /* synthetic */ nv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                if (ov9Var.h != null) {
                    ov9Var.h = null;
                    ov9Var.e = 0.0f;
                    ov9Var.g();
                    ov9Var.n.e();
                    nl3 nl3Var = ov9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        ov9Var.a.onFragmentDestroy();
                        ov9Var.removeAllViews();
                        ov9Var.a = null;
                        sv7.e().k(sv7.w4, new Object[0]);
                    }
                    ov9Var.d(false);
                    break;
                }
                break;
            default:
                if (ov9Var.h != null) {
                    ov9Var.h = null;
                    ov9Var.d(true);
                    break;
                }
                break;
        }
    }
}
