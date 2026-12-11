// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class du9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu9 b;

    public /* synthetic */ du9(eu9 eu9Var, byte b) {
        this.a = b;
        this.b = eu9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eu9 eu9Var = this.b;
        switch (b) {
            case 0:
                if (eu9Var.h != null) {
                    eu9Var.h = null;
                    eu9Var.e = 0.0f;
                    eu9Var.g();
                    eu9Var.n.e();
                    zk3 zk3Var = eu9Var.a;
                    if (zk3Var != null) {
                        zk3Var.onPause();
                        eu9Var.a.onFragmentDestroy();
                        eu9Var.removeAllViews();
                        eu9Var.a = null;
                        ru7.e().k(ru7.w4, new Object[0]);
                    }
                    eu9Var.d(false);
                    break;
                }
                break;
            default:
                if (eu9Var.h != null) {
                    eu9Var.h = null;
                    eu9Var.d(true);
                    break;
                }
                break;
        }
    }
}
