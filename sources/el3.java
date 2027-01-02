// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class el3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z89 b;
    public final /* synthetic */ fg3 c;
    public final /* synthetic */ hi3 d;

    public /* synthetic */ el3(hi3 hi3Var, z89 z89Var, fg3 fg3Var, byte b) {
        this.a = b;
        this.d = hi3Var;
        this.b = z89Var;
        this.c = fg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z89 z89Var = this.b;
        hi3 hi3Var = this.d;
        fg3 fg3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                fg3Var.setClipProgress(0.0f);
                fg3Var.setElevation(0.0f);
                hi3Var.d(z89Var);
                hi3Var.x.remove(z89Var);
                hi3Var.A();
                break;
            default:
                animator.removeAllListeners();
                fg3Var.setClipProgress(0.0f);
                fg3Var.setElevation(0.0f);
                hi3Var.d(z89Var);
                hi3Var.x.remove(z89Var);
                hi3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        hi3 hi3Var = this.d;
        switch (b) {
            case 0:
                hi3Var.y();
                break;
            default:
                hi3Var.y();
                break;
        }
    }
}
