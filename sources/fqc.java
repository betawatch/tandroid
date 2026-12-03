// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fqc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqc b;

    public /* synthetic */ fqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vl vlVar;
        vl vlVar2;
        byte b = this.a;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                qqcVar.i1 = null;
                qqcVar.f1 = 1.0f;
                qqcVar.Y0 = 0.0f;
                qqcVar.Z0 = 0.0f;
                qqcVar.s.invalidate();
                break;
            case 1:
                hrc.d().a.setAlpha(1.0f);
                pl.f3(new hqc(this, (byte) 1), 200L);
                break;
            case 2:
                qqcVar.L0.e();
                qqcVar.Z.setCornerRadius(-1.0f);
                qqcVar.E0 = false;
                qqcVar.Z.c0 = false;
                qqcVar.q0 = qqcVar.p0;
                qqcVar.y();
                break;
            case 3:
                for (bf0 bf0Var : qqcVar.W) {
                    em emVar = bf0Var.e;
                    if (emVar != null && (vlVar = emVar.k) != null) {
                        vlVar.u0 = true;
                        vlVar.w0(false);
                    }
                }
                break;
            case 4:
                qqcVar.s();
                for (bf0 bf0Var2 : qqcVar.W) {
                    em emVar2 = bf0Var2.e;
                    if (emVar2 != null && (vlVar2 = emVar2.k) != null) {
                        vlVar2.u0 = false;
                        vlVar2.x0();
                    }
                }
                qqcVar.S.setVisibility(8);
                break;
            case 5:
                qqcVar.F.setText(qf6.M0(2131743126, null));
                qqcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (qqcVar.a0.getTag() == null) {
                    qqcVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                qqcVar.Z.setTranslationX(0.0f);
                qqcVar.Z.setTranslationY(0.0f);
                qqcVar.Z.setScaleY(1.0f);
                qqcVar.Z.setScaleX(1.0f);
                qqcVar.Z.setVisibility(8);
                break;
            case 8:
                qqcVar.E.setVisibility(8);
                break;
            default:
                qqcVar.f0.setVisibility(8);
                break;
        }
    }
}
