// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv9 b;

    public /* synthetic */ jv9(kv9 kv9Var, byte b) {
        this.a = b;
        this.b = kv9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kv9 kv9Var = this.b;
        switch (b) {
            case 0:
                if (kv9Var.h != null) {
                    kv9Var.h = null;
                    kv9Var.e = 0.0f;
                    kv9Var.g();
                    kv9Var.n.e();
                    ml3 ml3Var = kv9Var.a;
                    if (ml3Var != null) {
                        ml3Var.onPause();
                        kv9Var.a.onFragmentDestroy();
                        kv9Var.removeAllViews();
                        kv9Var.a = null;
                        ov7.e().k(ov7.w4, new Object[0]);
                    }
                    kv9Var.d(false);
                    break;
                }
                break;
            default:
                if (kv9Var.h != null) {
                    kv9Var.h = null;
                    kv9Var.d(true);
                    break;
                }
                break;
        }
    }
}
