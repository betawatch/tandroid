// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ctf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;

    public /* synthetic */ ctf(ktf ktfVar, byte b) {
        this.a = b;
        this.b = ktfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vm vmVar;
        vm vmVar2;
        byte b = this.a;
        ktf ktfVar = this.b;
        switch (b) {
            case 0:
                ktfVar.l1 = null;
                ktfVar.i1 = 1.0f;
                ktfVar.b1 = 0.0f;
                ktfVar.c1 = 0.0f;
                ktfVar.s.invalidate();
                break;
            case 1:
                buf.d().a.setAlpha(1.0f);
                pm.i3(new fpf(this, (byte) 5), 200L);
                break;
            case 2:
                ktfVar.O0.e();
                ktfVar.c0.setCornerRadius(-1.0f);
                ktfVar.H0 = false;
                ktfVar.c0.f0 = false;
                ktfVar.t0 = ktfVar.s0;
                ktfVar.y();
                break;
            case 3:
                for (vf0 vf0Var : ktfVar.Z) {
                    en enVar = vf0Var.e;
                    if (enVar != null && (vmVar = enVar.k) != null) {
                        vmVar.x0 = true;
                        vmVar.u0(false);
                    }
                }
                break;
            case 4:
                ktfVar.s();
                for (vf0 vf0Var2 : ktfVar.Z) {
                    en enVar2 = vf0Var2.e;
                    if (enVar2 != null && (vmVar2 = enVar2.k) != null) {
                        vmVar2.x0 = false;
                        vmVar2.v0();
                    }
                }
                ktfVar.V.setVisibility(8);
                break;
            case 5:
                ktfVar.I.setText(md6.M0(2131742836, null));
                ktfVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (ktfVar.d0.getTag() == null) {
                    ktfVar.d0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                ktfVar.c0.setTranslationX(0.0f);
                ktfVar.c0.setTranslationY(0.0f);
                ktfVar.c0.setScaleY(1.0f);
                ktfVar.c0.setScaleX(1.0f);
                ktfVar.c0.setVisibility(8);
                break;
            case 8:
                ktfVar.H.setVisibility(8);
                break;
            default:
                ktfVar.i0.setVisibility(8);
                break;
        }
    }
}
