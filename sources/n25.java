// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n25 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q25 b;

    public /* synthetic */ n25(q25 q25Var, byte b) {
        this.a = b;
        this.b = q25Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q25 q25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                break;
        }
    }
}
