// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cxe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxe b;

    public /* synthetic */ cxe(oxe oxeVar, byte b) {
        this.a = b;
        this.b = oxeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oxe oxeVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                oxeVar.C0.invalidate();
                oxeVar.B0[1].setVisibility(8);
                oxeVar.h2 = null;
                break;
            case 1:
                oxeVar.O0[oxeVar.b1 == null ? (char) 2 : (char) 0].setVisibility(4);
                break;
            case 2:
                if (oxeVar.b1 == null) {
                    oxeVar.O0[0].setVisibility(4);
                    break;
                }
                break;
            case 3:
                oxeVar.G0 = null;
                break;
            case 4:
                if (oxeVar.I0.getTag() == null) {
                    oxeVar.I0.setVisibility(4);
                }
                oxeVar.M0 = null;
                break;
            case 5:
                if (oxeVar.J0.getTag() == null) {
                    oxeVar.J0.setVisibility(4);
                }
                oxeVar.N0 = null;
                break;
            case 6:
                yh1 yh1Var = oxeVar.m2;
                if (yh1Var != null) {
                    if (yh1Var.getParent() != null) {
                        ((ViewGroup) oxeVar.m2.getParent()).removeView(oxeVar.m2);
                    }
                    oxeVar.m2 = null;
                }
                oxeVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!oxeVar.u1.a()) {
                    oxeVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
