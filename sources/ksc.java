// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ksc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsc b;

    public /* synthetic */ ksc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = vscVar.e;
                View[] viewArr2 = vscVar.e;
                if (viewArr[1] != null) {
                    vscVar.G();
                    vscVar.h.put(vscVar.f[1], viewArr2[1]);
                    vscVar.removeView(viewArr2[1]);
                    vscVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                vscVar.T = null;
                vscVar.x(true);
                lsc lscVar = vscVar.N;
                if (lscVar != null) {
                    lscVar.w.invalidate();
                    vscVar.N.w.m1();
                    vscVar.N.invalidate();
                }
                vscVar.t();
                vscVar.K.e();
                break;
            case 1:
                vscVar.x = null;
                View[] viewArr3 = vscVar.e;
                if (viewArr3[1] != null) {
                    if (!vscVar.G) {
                        vscVar.G();
                    }
                    vscVar.h.put(vscVar.f[1], viewArr3[1]);
                    vscVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                vscVar.y = false;
                vscVar.J = false;
                lsc lscVar2 = vscVar.N;
                if (lscVar2 != null) {
                    lscVar2.setEnabled(true);
                }
                vscVar.x(false);
                vscVar.t();
                vscVar.K.e();
                break;
            case 2:
                vscVar.x = null;
                View[] viewArr4 = vscVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    vscVar.removeView(view);
                    viewArr4[1] = null;
                }
                vscVar.y = false;
                lsc lscVar3 = vscVar.N;
                if (lscVar3 != null) {
                    lscVar3.setEnabled(true);
                    lsc lscVar4 = vscVar.N;
                    lscVar4.K = false;
                    lscVar4.a = 1.0f;
                    lscVar4.w.m1();
                    vscVar.N.invalidate();
                    break;
                }
                break;
            default:
                vscVar.x = null;
                View[] viewArr5 = vscVar.e;
                if (viewArr5[1] != null) {
                    if (!vscVar.G) {
                        vscVar.G();
                    }
                    vscVar.h.put(vscVar.f[1], viewArr5[1]);
                    vscVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                vscVar.y = false;
                vscVar.J = false;
                lsc lscVar5 = vscVar.N;
                if (lscVar5 != null) {
                    lscVar5.setEnabled(true);
                }
                vscVar.x(false);
                vscVar.t();
                vscVar.K.e();
                break;
        }
    }
}
