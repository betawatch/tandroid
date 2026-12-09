// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class usc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ etc b;

    public /* synthetic */ usc(etc etcVar, byte b) {
        this.a = b;
        this.b = etcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                etcVar.i1 = null;
                etcVar.f1 = 1.0f;
                etcVar.Y0 = 0.0f;
                etcVar.Z0 = 0.0f;
                etcVar.s.invalidate();
                break;
            case 1:
                vtc.d().a.setAlpha(1.0f);
                bm.g3(new inc(this, (byte) 12), 200L);
                break;
            case 2:
                etcVar.L0.e();
                etcVar.Z.setCornerRadius(-1.0f);
                etcVar.E0 = false;
                etcVar.Z.c0 = false;
                etcVar.q0 = etcVar.p0;
                etcVar.y();
                break;
            case 3:
                for (lf0 lf0Var : etcVar.W) {
                    qm qmVar = lf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                break;
            case 4:
                etcVar.s();
                for (lf0 lf0Var2 : etcVar.W) {
                    qm qmVar2 = lf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                etcVar.S.setVisibility(8);
                break;
            case 5:
                etcVar.F.setText(kh6.M0(2131743075, null));
                etcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (etcVar.a0.getTag() == null) {
                    etcVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                etcVar.Z.setTranslationX(0.0f);
                etcVar.Z.setTranslationY(0.0f);
                etcVar.Z.setScaleY(1.0f);
                etcVar.Z.setScaleX(1.0f);
                etcVar.Z.setVisibility(8);
                break;
            case 8:
                etcVar.E.setVisibility(8);
                break;
            default:
                etcVar.f0.setVisibility(8);
                break;
        }
    }
}
