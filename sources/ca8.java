// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ca8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea8 b;

    public /* synthetic */ ca8(ea8 ea8Var, byte b) {
        this.a = b;
        this.b = ea8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ea8 ea8Var = this.b;
        switch (b) {
            case 0:
                ea8Var.v1 = null;
                break;
            default:
                ea8Var.w1 = null;
                break;
        }
    }
}
