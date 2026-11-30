// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ig8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg8 b;

    public /* synthetic */ ig8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 0:
                jg8Var.h = false;
                jg8Var.a = jg8Var.c;
                jg8Var.invalidate();
                int i = jg8Var.K;
                if (i >= 0) {
                    jg8Var.b(i);
                    jg8Var.K = -1;
                    break;
                }
                break;
            default:
                jg8Var.n = false;
                jg8Var.h = false;
                jg8Var.invalidate();
                int i2 = jg8Var.K;
                if (i2 >= 0) {
                    jg8Var.b(i2);
                    jg8Var.K = -1;
                }
                jg8Var.a();
                break;
        }
    }
}
