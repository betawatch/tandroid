// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c30 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q30 b;

    public /* synthetic */ c30(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                q30Var.b2 = false;
                break;
            case 1:
                q30Var.X1.setVisibility(4);
                q30Var.Y1.setImageBitmap(null);
                q30Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
