// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ y44 c;

    public /* synthetic */ v24(y44 y44Var, boolean z, byte b) {
        this.a = b;
        this.c = y44Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y44 y44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    y44Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    y44Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
