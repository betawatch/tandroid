// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b56 b;
    public final /* synthetic */ c56 c;

    public /* synthetic */ a56(c56 c56Var, b56 b56Var, byte b) {
        this.a = b;
        this.c = c56Var;
        this.b = b56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c56 c56Var = this.c;
        b56 b56Var = this.b;
        switch (b) {
            case 0:
                b56Var.f = null;
                c56Var.a();
                break;
            default:
                b56Var.f = null;
                c56Var.a();
                break;
        }
    }
}
