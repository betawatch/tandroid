// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e20 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;

    public /* synthetic */ e20(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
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
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.b2 = false;
                break;
            case 1:
                s20Var.X1.setVisibility(4);
                s20Var.Y1.setImageBitmap(null);
                s20Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
