// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq8 b;

    public /* synthetic */ bq8(fq8 fq8Var, byte b) {
        this.a = b;
        this.b = fq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fq8 fq8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (fq8Var.getParent() != null) {
                    ((ViewGroup) fq8Var.getParent()).removeView(fq8Var);
                    break;
                }
                break;
            case 1:
                if (fq8Var.getParent() != null) {
                    ((ViewGroup) fq8Var.getParent()).removeView(fq8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (fq8Var.getParent() != null) {
                    ((ViewGroup) fq8Var.getParent()).removeView(fq8Var);
                    break;
                }
                break;
        }
    }
}
