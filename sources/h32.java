// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ i32 b;

    public h32(i32 i32Var) {
        this.b = i32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i32 i32Var = this.b;
        switch (b) {
            case 0:
                ((k32) i32Var.d).Y.e();
                break;
            default:
                fl4 fl4Var = i32Var.b;
                fl4Var.setAlpha(1.0f);
                k89.w0(fl4Var);
                ((k32) i32Var.d).b0.N.removeView(fl4Var);
                break;
        }
    }

    public h32(i32 i32Var, k89 k89Var) {
        this.b = i32Var;
    }
}
