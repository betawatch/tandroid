// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class etf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtf b;

    public /* synthetic */ etf(mtf mtfVar, byte b) {
        this.a = b;
        this.b = mtfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vm vmVar;
        vm vmVar2;
        byte b = this.a;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                mtfVar.l1 = null;
                mtfVar.i1 = 1.0f;
                mtfVar.b1 = 0.0f;
                mtfVar.c1 = 0.0f;
                mtfVar.s.invalidate();
                break;
            case 1:
                duf.d().a.setAlpha(1.0f);
                pm.i3(new tof(this, (byte) 6), 200L);
                break;
            case 2:
                mtfVar.O0.e();
                mtfVar.c0.setCornerRadius(-1.0f);
                mtfVar.H0 = false;
                mtfVar.c0.f0 = false;
                mtfVar.t0 = mtfVar.s0;
                mtfVar.y();
                break;
            case 3:
                for (wf0 wf0Var : mtfVar.Z) {
                    en enVar = wf0Var.e;
                    if (enVar != null && (vmVar = enVar.k) != null) {
                        vmVar.x0 = true;
                        vmVar.u0(false);
                    }
                }
                break;
            case 4:
                mtfVar.s();
                for (wf0 wf0Var2 : mtfVar.Z) {
                    en enVar2 = wf0Var2.e;
                    if (enVar2 != null && (vmVar2 = enVar2.k) != null) {
                        vmVar2.x0 = false;
                        vmVar2.v0();
                    }
                }
                mtfVar.V.setVisibility(8);
                break;
            case 5:
                mtfVar.I.setText(rf6.M0(2131742898, null));
                mtfVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (mtfVar.d0.getTag() == null) {
                    mtfVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                mtfVar.c0.setTranslationX(0.0f);
                mtfVar.c0.setTranslationY(0.0f);
                mtfVar.c0.setScaleY(1.0f);
                mtfVar.c0.setScaleX(1.0f);
                mtfVar.c0.setVisibility(8);
                break;
            case 8:
                mtfVar.H.setVisibility(8);
                break;
            default:
                mtfVar.i0.setVisibility(8);
                break;
        }
    }
}
