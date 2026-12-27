// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ar3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo9 b;
    public final /* synthetic */ ul3 c;
    public final /* synthetic */ xn3 d;

    public /* synthetic */ ar3(xn3 xn3Var, qo9 qo9Var, ul3 ul3Var, byte b) {
        this.a = b;
        this.d = xn3Var;
        this.b = qo9Var;
        this.c = ul3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qo9 qo9Var = this.b;
        xn3 xn3Var = this.d;
        ul3 ul3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ul3Var.setClipProgress(0.0f);
                ul3Var.setElevation(0.0f);
                xn3Var.d(qo9Var);
                xn3Var.x.remove(qo9Var);
                xn3Var.A();
                break;
            default:
                animator.removeAllListeners();
                ul3Var.setClipProgress(0.0f);
                ul3Var.setElevation(0.0f);
                xn3Var.d(qo9Var);
                xn3Var.x.remove(qo9Var);
                xn3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xn3 xn3Var = this.d;
        switch (b) {
            case 0:
                xn3Var.y();
                break;
            default:
                xn3Var.y();
                break;
        }
    }
}
