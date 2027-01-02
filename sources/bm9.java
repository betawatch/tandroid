// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bm9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm9 b;

    public /* synthetic */ bm9(cm9 cm9Var, byte b) {
        this.a = b;
        this.b = cm9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cm9 cm9Var = this.b;
        switch (b) {
            case 0:
                if (cm9Var.h != null) {
                    cm9Var.h = null;
                    cm9Var.e = 0.0f;
                    cm9Var.g();
                    cm9Var.n.e();
                    fj3 fj3Var = cm9Var.a;
                    if (fj3Var != null) {
                        fj3Var.onPause();
                        cm9Var.a.onFragmentDestroy();
                        cm9Var.removeAllViews();
                        cm9Var.a = null;
                        jq7.e().k(jq7.A4, new Object[0]);
                    }
                    cm9Var.d(false);
                    break;
                }
                break;
            default:
                if (cm9Var.h != null) {
                    cm9Var.h = null;
                    cm9Var.d(true);
                    break;
                }
                break;
        }
    }
}
