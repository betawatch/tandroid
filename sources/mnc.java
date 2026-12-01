// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mnc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnc b;

    public /* synthetic */ mnc(xnc xncVar, byte b) {
        this.a = b;
        this.b = xncVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xnc xncVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = xncVar.e;
                View[] viewArr2 = xncVar.e;
                if (viewArr[1] != null) {
                    xncVar.G();
                    xncVar.h.put(xncVar.f[1], viewArr2[1]);
                    xncVar.removeView(viewArr2[1]);
                    xncVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                xncVar.T = null;
                xncVar.x(true);
                nnc nncVar = xncVar.N;
                if (nncVar != null) {
                    nncVar.w.invalidate();
                    xncVar.N.w.l1();
                    xncVar.N.invalidate();
                }
                xncVar.t();
                xncVar.K.e();
                break;
            case 1:
                xncVar.x = null;
                View[] viewArr3 = xncVar.e;
                if (viewArr3[1] != null) {
                    if (!xncVar.G) {
                        xncVar.G();
                    }
                    xncVar.h.put(xncVar.f[1], viewArr3[1]);
                    xncVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                xncVar.y = false;
                xncVar.J = false;
                nnc nncVar2 = xncVar.N;
                if (nncVar2 != null) {
                    nncVar2.setEnabled(true);
                }
                xncVar.x(false);
                xncVar.t();
                xncVar.K.e();
                break;
            case 2:
                xncVar.x = null;
                View[] viewArr4 = xncVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    xncVar.removeView(view);
                    viewArr4[1] = null;
                }
                xncVar.y = false;
                nnc nncVar3 = xncVar.N;
                if (nncVar3 != null) {
                    nncVar3.setEnabled(true);
                    nnc nncVar4 = xncVar.N;
                    nncVar4.K = false;
                    nncVar4.a = 1.0f;
                    nncVar4.w.l1();
                    xncVar.N.invalidate();
                    break;
                }
                break;
            default:
                xncVar.x = null;
                View[] viewArr5 = xncVar.e;
                if (viewArr5[1] != null) {
                    if (!xncVar.G) {
                        xncVar.G();
                    }
                    xncVar.h.put(xncVar.f[1], viewArr5[1]);
                    xncVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                xncVar.y = false;
                xncVar.J = false;
                nnc nncVar5 = xncVar.N;
                if (nncVar5 != null) {
                    nncVar5.setEnabled(true);
                }
                xncVar.x(false);
                xncVar.t();
                xncVar.K.e();
                break;
        }
    }
}
