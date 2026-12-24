// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fv8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv8 b;

    public /* synthetic */ fv8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.h = false;
                gv8Var.a = gv8Var.c;
                gv8Var.invalidate();
                int i = gv8Var.N;
                if (i >= 0) {
                    gv8Var.b(i);
                    gv8Var.N = -1;
                    break;
                }
                break;
            default:
                gv8Var.n = false;
                gv8Var.h = false;
                gv8Var.invalidate();
                int i2 = gv8Var.N;
                if (i2 >= 0) {
                    gv8Var.b(i2);
                    gv8Var.N = -1;
                }
                gv8Var.a();
                break;
        }
    }
}
