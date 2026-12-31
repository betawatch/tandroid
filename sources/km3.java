// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class km3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc9 b;
    public final /* synthetic */ hh3 c;
    public final /* synthetic */ kj3 d;

    public /* synthetic */ km3(kj3 kj3Var, rc9 rc9Var, hh3 hh3Var, byte b) {
        this.a = b;
        this.d = kj3Var;
        this.b = rc9Var;
        this.c = hh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc9 rc9Var = this.b;
        kj3 kj3Var = this.d;
        hh3 hh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                hh3Var.setClipProgress(0.0f);
                hh3Var.setElevation(0.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                break;
            default:
                animator.removeAllListeners();
                hh3Var.setClipProgress(0.0f);
                hh3Var.setElevation(0.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        kj3 kj3Var = this.d;
        switch (b) {
            case 0:
                kj3Var.y();
                break;
            default:
                kj3Var.y();
                break;
        }
    }
}
