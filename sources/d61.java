// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;

    public /* synthetic */ d61(e61 e61Var, byte b) {
        this.a = b;
        this.b = e61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                e61Var.Q = false;
                e61Var.e.t(null, false, true);
                break;
            default:
                e61Var.a0 = 1.0f;
                e61Var.invalidate();
                break;
        }
    }
}
