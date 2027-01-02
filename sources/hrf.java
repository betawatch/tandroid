// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hrf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ srf b;

    public /* synthetic */ hrf(srf srfVar, byte b) {
        this.a = b;
        this.b = srfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        srf srfVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = srfVar.e;
                View[] viewArr2 = srfVar.e;
                if (viewArr[1] != null) {
                    srfVar.G();
                    srfVar.h.put(srfVar.f[1], viewArr2[1]);
                    srfVar.removeView(viewArr2[1]);
                    srfVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                srfVar.W = null;
                srfVar.x(true);
                irf irfVar = srfVar.Q;
                if (irfVar != null) {
                    irfVar.w.invalidate();
                    srfVar.Q.w.n1();
                    srfVar.Q.invalidate();
                }
                srfVar.u();
                srfVar.N.e();
                break;
            case 1:
                srfVar.x = null;
                View[] viewArr3 = srfVar.e;
                if (viewArr3[1] != null) {
                    if (!srfVar.J) {
                        srfVar.G();
                    }
                    srfVar.h.put(srfVar.f[1], viewArr3[1]);
                    srfVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                srfVar.y = false;
                srfVar.M = false;
                irf irfVar2 = srfVar.Q;
                if (irfVar2 != null) {
                    irfVar2.setEnabled(true);
                }
                srfVar.x(false);
                srfVar.u();
                srfVar.N.e();
                break;
            case 2:
                srfVar.x = null;
                View[] viewArr4 = srfVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    srfVar.removeView(view);
                    viewArr4[1] = null;
                }
                srfVar.y = false;
                irf irfVar3 = srfVar.Q;
                if (irfVar3 != null) {
                    irfVar3.setEnabled(true);
                    irf irfVar4 = srfVar.Q;
                    irfVar4.N = false;
                    irfVar4.a = 1.0f;
                    irfVar4.w.n1();
                    srfVar.Q.invalidate();
                    break;
                }
                break;
            default:
                srfVar.x = null;
                View[] viewArr5 = srfVar.e;
                if (viewArr5[1] != null) {
                    if (!srfVar.J) {
                        srfVar.G();
                    }
                    srfVar.h.put(srfVar.f[1], viewArr5[1]);
                    srfVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                srfVar.y = false;
                srfVar.M = false;
                irf irfVar5 = srfVar.Q;
                if (irfVar5 != null) {
                    irfVar5.setEnabled(true);
                }
                srfVar.x(false);
                srfVar.u();
                srfVar.N.e();
                break;
        }
    }
}
