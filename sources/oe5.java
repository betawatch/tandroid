// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oe5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg5 b;
    public final /* synthetic */ vf5 c;

    public /* synthetic */ oe5(vf5 vf5Var, wg5 wg5Var, byte b) {
        this.a = b;
        this.c = vf5Var;
        this.b = wg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf5 vf5Var = this.c;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                if (wg5Var.getParent() != null) {
                    vf5Var.b.removeView(wg5Var);
                    break;
                }
                break;
            default:
                if (wg5Var.getParent() != null) {
                    vf5Var.b.removeView(wg5Var);
                    break;
                }
                break;
        }
    }
}
