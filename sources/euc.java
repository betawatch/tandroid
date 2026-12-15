// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class euc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;

    public /* synthetic */ euc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                oucVar.i1 = null;
                oucVar.f1 = 1.0f;
                oucVar.Y0 = 0.0f;
                oucVar.Z0 = 0.0f;
                oucVar.s.invalidate();
                break;
            case 1:
                fvc.d().a.setAlpha(1.0f);
                bm.g3(new koc(this, (byte) 13), 200L);
                break;
            case 2:
                oucVar.L0.e();
                oucVar.Z.setCornerRadius(-1.0f);
                oucVar.E0 = false;
                oucVar.Z.c0 = false;
                oucVar.q0 = oucVar.p0;
                oucVar.y();
                break;
            case 3:
                for (mf0 mf0Var : oucVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                break;
            case 4:
                oucVar.s();
                for (mf0 mf0Var2 : oucVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                oucVar.S.setVisibility(8);
                break;
            case 5:
                oucVar.F.setText(fi6.M0(2131743044, null));
                oucVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (oucVar.a0.getTag() == null) {
                    oucVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                oucVar.Z.setTranslationX(0.0f);
                oucVar.Z.setTranslationY(0.0f);
                oucVar.Z.setScaleY(1.0f);
                oucVar.Z.setScaleX(1.0f);
                oucVar.Z.setVisibility(8);
                break;
            case 8:
                oucVar.E.setVisibility(8);
                break;
            default:
                oucVar.f0.setVisibility(8);
                break;
        }
    }
}
