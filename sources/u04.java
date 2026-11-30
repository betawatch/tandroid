// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u04 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x24 c;

    public /* synthetic */ u04(x24 x24Var, boolean z, byte b) {
        this.a = b;
        this.c = x24Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x24 x24Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x24Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    x24Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
