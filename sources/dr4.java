// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dr4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er4 b;

    public /* synthetic */ dr4(er4 er4Var, byte b) {
        this.a = b;
        this.b = er4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        er4 er4Var = this.b;
        switch (b) {
            case 0:
                jq7.f(er4Var.r.a).j(er4Var.f);
                er4Var.requestLayout();
                break;
            default:
                er4Var.d = null;
                er4Var.a = null;
                er4Var.b = false;
                break;
        }
    }
}
