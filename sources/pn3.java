// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh9 b;
    public final /* synthetic */ ki3 c;
    public final /* synthetic */ nk3 d;

    public /* synthetic */ pn3(nk3 nk3Var, fh9 fh9Var, ki3 ki3Var, byte b) {
        this.a = b;
        this.d = nk3Var;
        this.b = fh9Var;
        this.c = ki3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fh9 fh9Var = this.b;
        nk3 nk3Var = this.d;
        ki3 ki3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(fh9Var);
                nk3Var.x.remove(fh9Var);
                nk3Var.A();
                break;
            default:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(fh9Var);
                nk3Var.x.remove(fh9Var);
                nk3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        nk3 nk3Var = this.d;
        switch (b) {
            case 0:
                nk3Var.y();
                break;
            default:
                nk3Var.y();
                break;
        }
    }
}
