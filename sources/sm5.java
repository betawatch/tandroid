// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm5 b;

    public /* synthetic */ sm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.d = null;
                xb5 xb5Var = new xb5(this, (byte) 13);
                wm5Var.e = xb5Var;
                bm.g3(xb5Var, wm5Var.w);
                break;
            default:
                wm5Var.setVisibility(4);
                wm5Var.c = null;
                wm5Var.d = null;
                break;
        }
    }
}
