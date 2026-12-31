// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iq9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;

    public /* synthetic */ iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                if (jq9Var.h != null) {
                    jq9Var.h = null;
                    jq9Var.e = 0.0f;
                    jq9Var.g();
                    jq9Var.n.e();
                    lk3 lk3Var = jq9Var.a;
                    if (lk3Var != null) {
                        lk3Var.onPause();
                        jq9Var.a.onFragmentDestroy();
                        jq9Var.removeAllViews();
                        jq9Var.a = null;
                        ws7.e().k(ws7.A4, new Object[0]);
                    }
                    jq9Var.d(false);
                    break;
                }
                break;
            default:
                if (jq9Var.h != null) {
                    jq9Var.h = null;
                    jq9Var.d(true);
                    break;
                }
                break;
        }
    }
}
