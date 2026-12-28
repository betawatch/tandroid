// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class chf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhf b;

    public /* synthetic */ chf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        tm tmVar;
        tm tmVar2;
        byte b = this.a;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                lhfVar.l1 = null;
                lhfVar.i1 = 1.0f;
                lhfVar.b1 = 0.0f;
                lhfVar.c1 = 0.0f;
                lhfVar.s.invalidate();
                break;
            case 1:
                eif.d().a.setAlpha(1.0f);
                nm.i3(new ehf(this, (byte) 1), 200L);
                break;
            case 2:
                lhfVar.O0.e();
                lhfVar.c0.setCornerRadius(-1.0f);
                lhfVar.H0 = false;
                lhfVar.c0.f0 = false;
                lhfVar.t0 = lhfVar.s0;
                lhfVar.y();
                break;
            case 3:
                for (cg0 cg0Var : lhfVar.Z) {
                    cn cnVar = cg0Var.e;
                    if (cnVar != null && (tmVar = cnVar.k) != null) {
                        tmVar.x0 = true;
                        tmVar.u0(false);
                    }
                }
                break;
            case 4:
                lhfVar.s();
                for (cg0 cg0Var2 : lhfVar.Z) {
                    cn cnVar2 = cg0Var2.e;
                    if (cnVar2 != null && (tmVar2 = cnVar2.k) != null) {
                        tmVar2.x0 = false;
                        tmVar2.v0();
                    }
                }
                lhfVar.V.setVisibility(8);
                break;
            case 5:
                lhfVar.I.setText(ki6.M0(2131742935, null));
                lhfVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (lhfVar.d0.getTag() == null) {
                    lhfVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                lhfVar.c0.setTranslationX(0.0f);
                lhfVar.c0.setTranslationY(0.0f);
                lhfVar.c0.setScaleY(1.0f);
                lhfVar.c0.setScaleX(1.0f);
                lhfVar.c0.setVisibility(8);
                break;
            case 8:
                lhfVar.H.setVisibility(8);
                break;
            default:
                lhfVar.i0.setVisibility(8);
                break;
        }
    }
}
