// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b30 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ b30(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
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
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.b2 = false;
                break;
            case 1:
                p30Var.X1.setVisibility(4);
                p30Var.Y1.setImageBitmap(null);
                p30Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
