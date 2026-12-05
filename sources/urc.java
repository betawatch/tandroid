// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class urc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esc b;

    public /* synthetic */ urc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vl vlVar;
        vl vlVar2;
        byte b = this.a;
        esc escVar = this.b;
        switch (b) {
            case 0:
                escVar.i1 = null;
                escVar.f1 = 1.0f;
                escVar.Y0 = 0.0f;
                escVar.Z0 = 0.0f;
                escVar.s.invalidate();
                break;
            case 1:
                vsc.d().a.setAlpha(1.0f);
                pl.f3(new nnc(this, (byte) 6), 200L);
                break;
            case 2:
                escVar.L0.e();
                escVar.Z.setCornerRadius(-1.0f);
                escVar.E0 = false;
                escVar.Z.c0 = false;
                escVar.q0 = escVar.p0;
                escVar.y();
                break;
            case 3:
                for (bf0 bf0Var : escVar.W) {
                    em emVar = bf0Var.e;
                    if (emVar != null && (vlVar = emVar.k) != null) {
                        vlVar.u0 = true;
                        vlVar.w0(false);
                    }
                }
                break;
            case 4:
                escVar.s();
                for (bf0 bf0Var2 : escVar.W) {
                    em emVar2 = bf0Var2.e;
                    if (emVar2 != null && (vlVar2 = emVar2.k) != null) {
                        vlVar2.u0 = false;
                        vlVar2.x0();
                    }
                }
                escVar.S.setVisibility(8);
                break;
            case 5:
                escVar.F.setText(ag6.M0(2131743083, null));
                escVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (escVar.a0.getTag() == null) {
                    escVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                escVar.Z.setTranslationX(0.0f);
                escVar.Z.setTranslationY(0.0f);
                escVar.Z.setScaleY(1.0f);
                escVar.Z.setScaleX(1.0f);
                escVar.Z.setVisibility(8);
                break;
            case 8:
                escVar.E.setVisibility(8);
                break;
            default:
                escVar.f0.setVisibility(8);
                break;
        }
    }
}
