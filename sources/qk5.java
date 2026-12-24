// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;
    public final /* synthetic */ yl5 c;

    public /* synthetic */ qk5(yl5 yl5Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.c = yl5Var;
        this.b = ym5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.c;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                if (ym5Var.getParent() != null) {
                    yl5Var.b.removeView(ym5Var);
                    break;
                }
                break;
            default:
                if (ym5Var.getParent() != null) {
                    yl5Var.b.removeView(ym5Var);
                    break;
                }
                break;
        }
    }
}
