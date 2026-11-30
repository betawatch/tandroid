// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class umc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ enc b;

    public /* synthetic */ umc(enc encVar, byte b) {
        this.a = b;
        this.b = encVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ml mlVar;
        ml mlVar2;
        byte b = this.a;
        enc encVar = this.b;
        switch (b) {
            case 0:
                encVar.i1 = null;
                encVar.f1 = 1.0f;
                encVar.Y0 = 0.0f;
                encVar.Z0 = 0.0f;
                encVar.s.invalidate();
                break;
            case 1:
                wnc.d().a.setAlpha(1.0f);
                gl.e3(new l1c(this, (byte) 26), 200L);
                break;
            case 2:
                encVar.L0.e();
                encVar.Z.setCornerRadius(-1.0f);
                encVar.E0 = false;
                encVar.Z.c0 = false;
                encVar.q0 = encVar.p0;
                encVar.y();
                break;
            case 3:
                for (de0 de0Var : encVar.W) {
                    vl vlVar = de0Var.e;
                    if (vlVar != null && (mlVar = vlVar.k) != null) {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                }
                break;
            case 4:
                encVar.s();
                for (de0 de0Var2 : encVar.W) {
                    vl vlVar2 = de0Var2.e;
                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                        mlVar2.u0 = false;
                        mlVar2.x0();
                    }
                }
                encVar.S.setVisibility(8);
                break;
            case 5:
                encVar.F.setText(sc6.M0(2131743134, null));
                encVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (encVar.a0.getTag() == null) {
                    encVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                encVar.Z.setTranslationX(0.0f);
                encVar.Z.setTranslationY(0.0f);
                encVar.Z.setScaleY(1.0f);
                encVar.Z.setScaleX(1.0f);
                encVar.Z.setVisibility(8);
                break;
            case 8:
                encVar.E.setVisibility(8);
                break;
            default:
                encVar.f0.setVisibility(8);
                break;
        }
    }
}
