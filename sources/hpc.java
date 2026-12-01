// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hpc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ spc b;

    public /* synthetic */ hpc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ml mlVar;
        ml mlVar2;
        byte b = this.a;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                spcVar.i1 = null;
                spcVar.f1 = 1.0f;
                spcVar.Y0 = 0.0f;
                spcVar.Z0 = 0.0f;
                spcVar.s.invalidate();
                break;
            case 1:
                jqc.d().a.setAlpha(1.0f);
                gl.e3(new kpc(this, (byte) 0), 200L);
                break;
            case 2:
                spcVar.L0.e();
                spcVar.Z.setCornerRadius(-1.0f);
                spcVar.E0 = false;
                spcVar.Z.c0 = false;
                spcVar.q0 = spcVar.p0;
                spcVar.y();
                break;
            case 3:
                for (ne0 ne0Var : spcVar.W) {
                    vl vlVar = ne0Var.e;
                    if (vlVar != null && (mlVar = vlVar.k) != null) {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                }
                break;
            case 4:
                spcVar.s();
                for (ne0 ne0Var2 : spcVar.W) {
                    vl vlVar2 = ne0Var2.e;
                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                        mlVar2.u0 = false;
                        mlVar2.x0();
                    }
                }
                spcVar.S.setVisibility(8);
                break;
            case 5:
                spcVar.F.setText(ve6.M0(2131743134, null));
                spcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (spcVar.a0.getTag() == null) {
                    spcVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                spcVar.Z.setTranslationX(0.0f);
                spcVar.Z.setTranslationY(0.0f);
                spcVar.Z.setScaleY(1.0f);
                spcVar.Z.setScaleX(1.0f);
                spcVar.Z.setVisibility(8);
                break;
            case 8:
                spcVar.E.setVisibility(8);
                break;
            default:
                spcVar.f0.setVisibility(8);
                break;
        }
    }
}
