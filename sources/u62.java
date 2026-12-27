// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ v62 b;

    public u62(v62 v62Var) {
        this.b = v62Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v62 v62Var = this.b;
        switch (b) {
            case 0:
                ((x62) v62Var.d).Y.e();
                break;
            default:
                ht4 ht4Var = v62Var.b;
                ht4Var.setAlpha(1.0f);
                bo9.w0(ht4Var);
                ((x62) v62Var.d).b0.N.removeView(ht4Var);
                break;
        }
    }

    public u62(v62 v62Var, bo9 bo9Var) {
        this.b = v62Var;
    }
}
