// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class doc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noc b;

    public /* synthetic */ doc(noc nocVar, byte b) {
        this.a = b;
        this.b = nocVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nl nlVar;
        nl nlVar2;
        byte b = this.a;
        noc nocVar = this.b;
        switch (b) {
            case 0:
                nocVar.i1 = null;
                nocVar.f1 = 1.0f;
                nocVar.Y0 = 0.0f;
                nocVar.Z0 = 0.0f;
                nocVar.s.invalidate();
                break;
            case 1:
                fpc.d().a.setAlpha(1.0f);
                hl.e3(new y1c(this, (byte) 28), 200L);
                break;
            case 2:
                nocVar.L0.e();
                nocVar.Z.setCornerRadius(-1.0f);
                nocVar.E0 = false;
                nocVar.Z.c0 = false;
                nocVar.q0 = nocVar.p0;
                nocVar.y();
                break;
            case 3:
                for (de0 de0Var : nocVar.W) {
                    wl wlVar = de0Var.e;
                    if (wlVar != null && (nlVar = wlVar.k) != null) {
                        nlVar.u0 = true;
                        nlVar.w0(false);
                    }
                }
                break;
            case 4:
                nocVar.s();
                for (de0 de0Var2 : nocVar.W) {
                    wl wlVar2 = de0Var2.e;
                    if (wlVar2 != null && (nlVar2 = wlVar2.k) != null) {
                        nlVar2.u0 = false;
                        nlVar2.x0();
                    }
                }
                nocVar.S.setVisibility(8);
                break;
            case 5:
                nocVar.F.setText(xd6.M0(2131743134, null));
                nocVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (nocVar.a0.getTag() == null) {
                    nocVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                nocVar.Z.setTranslationX(0.0f);
                nocVar.Z.setTranslationY(0.0f);
                nocVar.Z.setScaleY(1.0f);
                nocVar.Z.setScaleX(1.0f);
                nocVar.Z.setVisibility(8);
                break;
            case 8:
                nocVar.E.setVisibility(8);
                break;
            default:
                nocVar.f0.setVisibility(8);
                break;
        }
    }
}
