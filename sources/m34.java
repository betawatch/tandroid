// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p54 c;

    public /* synthetic */ m34(p54 p54Var, boolean z, byte b) {
        this.a = b;
        this.c = p54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    p54Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
