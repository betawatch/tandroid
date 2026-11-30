// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a95 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb5 b;
    public final /* synthetic */ ha5 c;

    public /* synthetic */ a95(ha5 ha5Var, hb5 hb5Var, byte b) {
        this.a = b;
        this.c = ha5Var;
        this.b = hb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha5 ha5Var = this.c;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                if (hb5Var.getParent() != null) {
                    ha5Var.b.removeView(hb5Var);
                    break;
                }
                break;
            default:
                if (hb5Var.getParent() != null) {
                    ha5Var.b.removeView(hb5Var);
                    break;
                }
                break;
        }
    }
}
