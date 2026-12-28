// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iff extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tff b;

    public /* synthetic */ iff(tff tffVar, byte b) {
        this.a = b;
        this.b = tffVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tff tffVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = tffVar.e;
                View[] viewArr2 = tffVar.e;
                if (viewArr[1] != null) {
                    tffVar.G();
                    tffVar.h.put(tffVar.f[1], viewArr2[1]);
                    tffVar.removeView(viewArr2[1]);
                    tffVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                tffVar.W = null;
                tffVar.x(true);
                jff jffVar = tffVar.Q;
                if (jffVar != null) {
                    jffVar.w.invalidate();
                    tffVar.Q.w.n1();
                    tffVar.Q.invalidate();
                }
                tffVar.u();
                tffVar.N.e();
                break;
            case 1:
                tffVar.x = null;
                View[] viewArr3 = tffVar.e;
                if (viewArr3[1] != null) {
                    if (!tffVar.J) {
                        tffVar.G();
                    }
                    tffVar.h.put(tffVar.f[1], viewArr3[1]);
                    tffVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                tffVar.y = false;
                tffVar.M = false;
                jff jffVar2 = tffVar.Q;
                if (jffVar2 != null) {
                    jffVar2.setEnabled(true);
                }
                tffVar.x(false);
                tffVar.u();
                tffVar.N.e();
                break;
            case 2:
                tffVar.x = null;
                View[] viewArr4 = tffVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    tffVar.removeView(view);
                    viewArr4[1] = null;
                }
                tffVar.y = false;
                jff jffVar3 = tffVar.Q;
                if (jffVar3 != null) {
                    jffVar3.setEnabled(true);
                    jff jffVar4 = tffVar.Q;
                    jffVar4.N = false;
                    jffVar4.a = 1.0f;
                    jffVar4.w.n1();
                    tffVar.Q.invalidate();
                    break;
                }
                break;
            default:
                tffVar.x = null;
                View[] viewArr5 = tffVar.e;
                if (viewArr5[1] != null) {
                    if (!tffVar.J) {
                        tffVar.G();
                    }
                    tffVar.h.put(tffVar.f[1], viewArr5[1]);
                    tffVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                tffVar.y = false;
                tffVar.M = false;
                jff jffVar5 = tffVar.Q;
                if (jffVar5 != null) {
                    jffVar5.setEnabled(true);
                }
                tffVar.x(false);
                tffVar.u();
                tffVar.N.e();
                break;
        }
    }
}
