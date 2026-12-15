// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class muc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wuc b;

    public /* synthetic */ muc(wuc wucVar, byte b) {
        this.a = b;
        this.b = wucVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                wucVar.i1 = null;
                wucVar.f1 = 1.0f;
                wucVar.Y0 = 0.0f;
                wucVar.Z0 = 0.0f;
                wucVar.s.invalidate();
                break;
            case 1:
                nvc.d().a.setAlpha(1.0f);
                bm.g3(new roc(this, (byte) 13), 200L);
                break;
            case 2:
                wucVar.L0.e();
                wucVar.Z.setCornerRadius(-1.0f);
                wucVar.E0 = false;
                wucVar.Z.c0 = false;
                wucVar.q0 = wucVar.p0;
                wucVar.y();
                break;
            case 3:
                for (mf0 mf0Var : wucVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                break;
            case 4:
                wucVar.s();
                for (mf0 mf0Var2 : wucVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                wucVar.S.setVisibility(8);
                break;
            case 5:
                wucVar.F.setText(hi6.M0(2131743044, null));
                wucVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (wucVar.a0.getTag() == null) {
                    wucVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                wucVar.Z.setTranslationX(0.0f);
                wucVar.Z.setTranslationY(0.0f);
                wucVar.Z.setScaleY(1.0f);
                wucVar.Z.setScaleX(1.0f);
                wucVar.Z.setVisibility(8);
                break;
            case 8:
                wucVar.E.setVisibility(8);
                break;
            default:
                wucVar.f0.setVisibility(8);
                break;
        }
    }
}
