// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class el8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl8 b;

    public /* synthetic */ el8(fl8 fl8Var, byte b) {
        this.a = b;
        this.b = fl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fl8 fl8Var = this.b;
        switch (b) {
            case 0:
                fl8Var.a.n.setVisibility(8);
                break;
            default:
                fl8Var.a.h.setVisibility(8);
                break;
        }
    }
}
