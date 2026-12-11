// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class md2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td2 b;

    public /* synthetic */ md2(td2 td2Var, byte b) {
        this.a = b;
        this.b = td2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td2 td2Var = this.b;
        switch (b) {
            case 0:
                td2Var.S5.O0 = true;
                td2Var.invalidate();
                break;
            default:
                td2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
