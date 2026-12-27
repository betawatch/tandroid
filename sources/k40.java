// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k40 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;

    public /* synthetic */ k40(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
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
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y40Var.e2 = false;
                break;
            case 1:
                y40Var.a2.setVisibility(4);
                y40Var.b2.setImageBitmap(null);
                y40Var.e2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
