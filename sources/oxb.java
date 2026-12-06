// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oxb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyb b;

    public /* synthetic */ oxb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jybVar.z0.invalidate();
                jybVar.y0[1].setVisibility(8);
                jybVar.e2 = null;
                break;
            case 1:
                jybVar.D0 = null;
                break;
            case 2:
                if (jybVar.F0.getTag() == null) {
                    jybVar.F0.setVisibility(4);
                }
                jybVar.J0 = null;
                break;
            case 3:
                if (jybVar.G0.getTag() == null) {
                    jybVar.G0.setVisibility(4);
                }
                jybVar.K0 = null;
                break;
            case 4:
                ni1 ni1Var = jybVar.j2;
                if (ni1Var != null) {
                    if (ni1Var.getParent() != null) {
                        ((ViewGroup) jybVar.j2.getParent()).removeView(jybVar.j2);
                    }
                    jybVar.j2 = null;
                }
                jybVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!jybVar.r1.b()) {
                    jybVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
