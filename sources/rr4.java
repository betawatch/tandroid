// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rr4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr4 b;

    public /* synthetic */ rr4(sr4 sr4Var, byte b) {
        this.a = b;
        this.b = sr4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sr4 sr4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = sr4Var.Q;
                sr4Var.P = iArr;
                sr4Var.R = 0.0f;
                sr4Var.c(iArr, 0);
                if (sr4Var.isAttachedToWindow()) {
                    pm.i3(sr4Var.U, 2000L);
                    break;
                }
                break;
            default:
                sr4Var.c0 = 1.0f;
                sr4Var.invalidate();
                break;
        }
    }
}
