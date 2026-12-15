// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ o54 c;

    public /* synthetic */ l34(o54 o54Var, boolean z, byte b) {
        this.a = b;
        this.c = o54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o54 o54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    o54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    o54Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
