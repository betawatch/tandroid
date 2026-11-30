// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh5 b;

    public /* synthetic */ gh5(kh5 kh5Var, byte b) {
        this.a = b;
        this.b = kh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh5 kh5Var = this.b;
        switch (b) {
            case 0:
                kh5Var.d = null;
                ib5 ib5Var = new ib5(this, (byte) 6);
                kh5Var.e = ib5Var;
                gl.e3(ib5Var, kh5Var.w);
                break;
            default:
                kh5Var.setVisibility(4);
                kh5Var.c = null;
                kh5Var.d = null;
                break;
        }
    }
}
