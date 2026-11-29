// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fnc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnc b;

    public /* synthetic */ fnc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nm nmVar;
        nm nmVar2;
        byte b = this.a;
        pnc pncVar = this.b;
        switch (b) {
            case 0:
                pncVar.i1 = null;
                pncVar.f1 = 1.0f;
                pncVar.Y0 = 0.0f;
                pncVar.Z0 = 0.0f;
                pncVar.s.invalidate();
                break;
            case 1:
                hoc.d().a.setAlpha(1.0f);
                hm.d3(new l0c(this, (byte) 28), 200L);
                break;
            case 2:
                pncVar.L0.e();
                pncVar.Z.setCornerRadius(-1.0f);
                pncVar.E0 = false;
                pncVar.Z.c0 = false;
                pncVar.q0 = pncVar.p0;
                pncVar.y();
                break;
            case 3:
                for (df0 df0Var : pncVar.W) {
                    wm wmVar = df0Var.e;
                    if (wmVar != null && (nmVar = wmVar.k) != null) {
                        nmVar.u0 = true;
                        nmVar.w0(false);
                    }
                }
                break;
            case 4:
                pncVar.s();
                for (df0 df0Var2 : pncVar.W) {
                    wm wmVar2 = df0Var2.e;
                    if (wmVar2 != null && (nmVar2 = wmVar2.k) != null) {
                        nmVar2.u0 = false;
                        nmVar2.x0();
                    }
                }
                pncVar.S.setVisibility(8);
                break;
            case 5:
                pncVar.F.setText(nd6.M0(2131743110, null));
                pncVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (pncVar.a0.getTag() == null) {
                    pncVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                pncVar.Z.setTranslationX(0.0f);
                pncVar.Z.setTranslationY(0.0f);
                pncVar.Z.setScaleY(1.0f);
                pncVar.Z.setScaleX(1.0f);
                pncVar.Z.setVisibility(8);
                break;
            case 8:
                pncVar.E.setVisibility(8);
                break;
            default:
                pncVar.f0.setVisibility(8);
                break;
        }
    }
}
