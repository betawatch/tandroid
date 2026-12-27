// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oqe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqe b;

    public /* synthetic */ oqe(yqe yqeVar, byte b) {
        this.a = b;
        this.b = yqeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gn gnVar;
        gn gnVar2;
        byte b = this.a;
        yqe yqeVar = this.b;
        switch (b) {
            case 0:
                yqeVar.l1 = null;
                yqeVar.i1 = 1.0f;
                yqeVar.b1 = 0.0f;
                yqeVar.c1 = 0.0f;
                yqeVar.s.invalidate();
                break;
            case 1:
                sre.d().a.setAlpha(1.0f);
                an.i3(new g8e(this, (byte) 28), 200L);
                break;
            case 2:
                yqeVar.O0.e();
                yqeVar.c0.setCornerRadius(-1.0f);
                yqeVar.H0 = false;
                yqeVar.c0.f0 = false;
                yqeVar.t0 = yqeVar.s0;
                yqeVar.y();
                break;
            case 3:
                for (vg0 vg0Var : yqeVar.Z) {
                    pn pnVar = vg0Var.e;
                    if (pnVar != null && (gnVar = pnVar.k) != null) {
                        gnVar.x0 = true;
                        gnVar.v0(false);
                    }
                }
                break;
            case 4:
                yqeVar.s();
                for (vg0 vg0Var2 : yqeVar.Z) {
                    pn pnVar2 = vg0Var2.e;
                    if (pnVar2 != null && (gnVar2 = pnVar2.k) != null) {
                        gnVar2.x0 = false;
                        gnVar2.w0();
                    }
                }
                yqeVar.V.setVisibility(8);
                break;
            case 5:
                yqeVar.I.setText(qo6.M0(2131742935, null));
                yqeVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (yqeVar.d0.getTag() == null) {
                    yqeVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                yqeVar.c0.setTranslationX(0.0f);
                yqeVar.c0.setTranslationY(0.0f);
                yqeVar.c0.setScaleY(1.0f);
                yqeVar.c0.setScaleX(1.0f);
                yqeVar.c0.setVisibility(8);
                break;
            case 8:
                yqeVar.H.setVisibility(8);
                break;
            default:
                yqeVar.i0.setVisibility(8);
                break;
        }
    }
}
