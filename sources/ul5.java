// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ul5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ ul5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.d = null;
                cb5 cb5Var = new cb5(this, (byte) 12);
                yl5Var.e = cb5Var;
                am.g3(cb5Var, yl5Var.w);
                break;
            default:
                yl5Var.setVisibility(4);
                yl5Var.c = null;
                yl5Var.d = null;
                break;
        }
    }
}
