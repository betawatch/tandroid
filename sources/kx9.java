// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kx9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx9 b;

    public /* synthetic */ kx9(lx9 lx9Var, byte b) {
        this.a = b;
        this.b = lx9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lx9 lx9Var = this.b;
        switch (b) {
            case 0:
                if (lx9Var.h != null) {
                    lx9Var.h = null;
                    lx9Var.e = 0.0f;
                    lx9Var.g();
                    lx9Var.n.e();
                    ml3 ml3Var = lx9Var.a;
                    if (ml3Var != null) {
                        ml3Var.onPause();
                        lx9Var.a.onFragmentDestroy();
                        lx9Var.removeAllViews();
                        lx9Var.a = null;
                        xw7.e().k(xw7.z4, new Object[0]);
                    }
                    lx9Var.d(false);
                    break;
                }
                break;
            default:
                if (lx9Var.h != null) {
                    lx9Var.h = null;
                    lx9Var.d(true);
                    break;
                }
                break;
        }
    }
}
