// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gq9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq9 b;

    public /* synthetic */ gq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                if (hq9Var.h != null) {
                    hq9Var.h = null;
                    hq9Var.e = 0.0f;
                    hq9Var.g();
                    hq9Var.n.e();
                    ej3 ej3Var = hq9Var.a;
                    if (ej3Var != null) {
                        ej3Var.onPause();
                        hq9Var.a.onFragmentDestroy();
                        hq9Var.removeAllViews();
                        hq9Var.a = null;
                        lq7.e().k(lq7.u4, new Object[0]);
                    }
                    hq9Var.d(false);
                    break;
                }
                break;
            default:
                if (hq9Var.h != null) {
                    hq9Var.h = null;
                    hq9Var.d(true);
                    break;
                }
                break;
        }
    }
}
