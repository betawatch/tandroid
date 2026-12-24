// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv4 b;

    public /* synthetic */ fv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = gv4Var.N;
                gv4Var.M = iArr;
                gv4Var.O = 0.0f;
                gv4Var.c(iArr, 0);
                if (gv4Var.isAttachedToWindow()) {
                    bm.h3(gv4Var.R, 2000L);
                    break;
                }
                break;
            default:
                gv4Var.W = 1.0f;
                gv4Var.invalidate();
                break;
        }
    }
}
