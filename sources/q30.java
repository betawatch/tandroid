// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q30 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;

    public /* synthetic */ q30(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.u2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                e40Var.e2 = false;
                break;
            case 1:
                e40Var.a2.setVisibility(4);
                e40Var.b2.setImageBitmap(null);
                e40Var.e2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
