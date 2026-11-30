// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ w32 b;

    public v32(w32 w32Var) {
        this.b = w32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                ((y32) w32Var.d).V.e();
                break;
            default:
                pl4 pl4Var = w32Var.b;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                ((y32) w32Var.d).Y.r.removeView(pl4Var);
                break;
        }
    }

    public v32(w32 w32Var, y99 y99Var) {
        this.b = w32Var;
    }
}
