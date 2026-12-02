// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kpc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ kpc(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ml mlVar;
        ml mlVar2;
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.i1 = null;
                vpcVar.f1 = 1.0f;
                vpcVar.Y0 = 0.0f;
                vpcVar.Z0 = 0.0f;
                vpcVar.s.invalidate();
                break;
            case 1:
                mqc.d().a.setAlpha(1.0f);
                gl.e3(new lpc(this, (byte) 2), 200L);
                break;
            case 2:
                vpcVar.L0.e();
                vpcVar.Z.setCornerRadius(-1.0f);
                vpcVar.E0 = false;
                vpcVar.Z.c0 = false;
                vpcVar.q0 = vpcVar.p0;
                vpcVar.y();
                break;
            case 3:
                for (ne0 ne0Var : vpcVar.W) {
                    vl vlVar = ne0Var.e;
                    if (vlVar != null && (mlVar = vlVar.k) != null) {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                }
                break;
            case 4:
                vpcVar.s();
                for (ne0 ne0Var2 : vpcVar.W) {
                    vl vlVar2 = ne0Var2.e;
                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                        mlVar2.u0 = false;
                        mlVar2.x0();
                    }
                }
                vpcVar.S.setVisibility(8);
                break;
            case 5:
                vpcVar.F.setText(ue6.M0(2131743129, null));
                vpcVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (vpcVar.a0.getTag() == null) {
                    vpcVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                vpcVar.Z.setTranslationX(0.0f);
                vpcVar.Z.setTranslationY(0.0f);
                vpcVar.Z.setScaleY(1.0f);
                vpcVar.Z.setScaleX(1.0f);
                vpcVar.Z.setVisibility(8);
                break;
            case 8:
                vpcVar.E.setVisibility(8);
                break;
            default:
                vpcVar.f0.setVisibility(8);
                break;
        }
    }
}
