// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class quc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ avc b;

    public /* synthetic */ quc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                avcVar.i1 = null;
                avcVar.f1 = 1.0f;
                avcVar.Y0 = 0.0f;
                avcVar.Z0 = 0.0f;
                avcVar.s.invalidate();
                break;
            case 1:
                rvc.d().a.setAlpha(1.0f);
                bm.g3(new tlc(this, (byte) 14), 200L);
                break;
            case 2:
                avcVar.L0.e();
                avcVar.Z.setCornerRadius(-1.0f);
                avcVar.E0 = false;
                avcVar.Z.c0 = false;
                avcVar.q0 = avcVar.p0;
                avcVar.y();
                break;
            case 3:
                for (mf0 mf0Var : avcVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                }
                break;
            case 4:
                avcVar.s();
                for (mf0 mf0Var2 : avcVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.x0();
                    }
                }
                avcVar.S.setVisibility(8);
                break;
            case 5:
                avcVar.F.setText(ki6.M0(2131743044, null));
                avcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (avcVar.a0.getTag() == null) {
                    avcVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                avcVar.Z.setTranslationX(0.0f);
                avcVar.Z.setTranslationY(0.0f);
                avcVar.Z.setScaleY(1.0f);
                avcVar.Z.setScaleX(1.0f);
                avcVar.Z.setVisibility(8);
                break;
            case 8:
                avcVar.E.setVisibility(8);
                break;
            default:
                avcVar.f0.setVisibility(8);
                break;
        }
    }
}
