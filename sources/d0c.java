// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d0c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ d0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                y0cVar.z0.invalidate();
                y0cVar.y0[1].setVisibility(8);
                y0cVar.e2 = null;
                break;
            case 1:
                y0cVar.D0 = null;
                break;
            case 2:
                if (y0cVar.F0.getTag() == null) {
                    y0cVar.F0.setVisibility(4);
                }
                y0cVar.J0 = null;
                break;
            case 3:
                if (y0cVar.G0.getTag() == null) {
                    y0cVar.G0.setVisibility(4);
                }
                y0cVar.K0 = null;
                break;
            case 4:
                si1 si1Var = y0cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) y0cVar.j2.getParent()).removeView(y0cVar.j2);
                    }
                    y0cVar.j2 = null;
                }
                y0cVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!y0cVar.r1.a()) {
                    y0cVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
