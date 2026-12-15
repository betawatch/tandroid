// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class usc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftc b;

    public /* synthetic */ usc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = ftcVar.e;
                View[] viewArr2 = ftcVar.e;
                if (viewArr[1] != null) {
                    ftcVar.G();
                    ftcVar.h.put(ftcVar.f[1], viewArr2[1]);
                    ftcVar.removeView(viewArr2[1]);
                    ftcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                ftcVar.T = null;
                ftcVar.x(true);
                vsc vscVar = ftcVar.N;
                if (vscVar != null) {
                    vscVar.w.invalidate();
                    ftcVar.N.w.m1();
                    ftcVar.N.invalidate();
                }
                ftcVar.t();
                ftcVar.K.e();
                break;
            case 1:
                ftcVar.x = null;
                View[] viewArr3 = ftcVar.e;
                if (viewArr3[1] != null) {
                    if (!ftcVar.G) {
                        ftcVar.G();
                    }
                    ftcVar.h.put(ftcVar.f[1], viewArr3[1]);
                    ftcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                ftcVar.y = false;
                ftcVar.J = false;
                vsc vscVar2 = ftcVar.N;
                if (vscVar2 != null) {
                    vscVar2.setEnabled(true);
                }
                ftcVar.x(false);
                ftcVar.t();
                ftcVar.K.e();
                break;
            case 2:
                ftcVar.x = null;
                View[] viewArr4 = ftcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    ftcVar.removeView(view);
                    viewArr4[1] = null;
                }
                ftcVar.y = false;
                vsc vscVar3 = ftcVar.N;
                if (vscVar3 != null) {
                    vscVar3.setEnabled(true);
                    vsc vscVar4 = ftcVar.N;
                    vscVar4.K = false;
                    vscVar4.a = 1.0f;
                    vscVar4.w.m1();
                    ftcVar.N.invalidate();
                    break;
                }
                break;
            default:
                ftcVar.x = null;
                View[] viewArr5 = ftcVar.e;
                if (viewArr5[1] != null) {
                    if (!ftcVar.G) {
                        ftcVar.G();
                    }
                    ftcVar.h.put(ftcVar.f[1], viewArr5[1]);
                    ftcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                ftcVar.y = false;
                ftcVar.J = false;
                vsc vscVar5 = ftcVar.N;
                if (vscVar5 != null) {
                    vscVar5.setEnabled(true);
                }
                ftcVar.x(false);
                ftcVar.t();
                ftcVar.K.e();
                break;
        }
    }
}
