// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h96 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;
    public final /* synthetic */ j96 c;

    public /* synthetic */ h96(j96 j96Var, i96 i96Var, byte b) {
        this.a = b;
        this.c = j96Var;
        this.b = i96Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j96 j96Var = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.f = null;
                j96Var.a();
                break;
            default:
                i96Var.f = null;
                j96Var.a();
                break;
        }
    }
}
