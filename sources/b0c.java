// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b0c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0c b;

    public /* synthetic */ b0c(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w0c w0cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                w0cVar.z0.invalidate();
                w0cVar.y0[1].setVisibility(8);
                w0cVar.e2 = null;
                break;
            case 1:
                w0cVar.D0 = null;
                break;
            case 2:
                if (w0cVar.F0.getTag() == null) {
                    w0cVar.F0.setVisibility(4);
                }
                w0cVar.J0 = null;
                break;
            case 3:
                if (w0cVar.G0.getTag() == null) {
                    w0cVar.G0.setVisibility(4);
                }
                w0cVar.K0 = null;
                break;
            case 4:
                si1 si1Var = w0cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) w0cVar.j2.getParent()).removeView(w0cVar.j2);
                    }
                    w0cVar.j2 = null;
                }
                w0cVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!w0cVar.r1.a()) {
                    w0cVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
