// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class blc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mlc b;

    public /* synthetic */ blc(mlc mlcVar, byte b) {
        this.a = b;
        this.b = mlcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mlc mlcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = mlcVar.e;
                View[] viewArr2 = mlcVar.e;
                if (viewArr[1] != null) {
                    mlcVar.H();
                    mlcVar.h.put(mlcVar.f[1], viewArr2[1]);
                    mlcVar.removeView(viewArr2[1]);
                    mlcVar.G(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                mlcVar.T = null;
                mlcVar.y(true);
                clc clcVar = mlcVar.N;
                if (clcVar != null) {
                    clcVar.w.invalidate();
                    mlcVar.N.w.k1();
                    mlcVar.N.invalidate();
                }
                mlcVar.v();
                mlcVar.K.e();
                break;
            case 1:
                mlcVar.x = null;
                View[] viewArr3 = mlcVar.e;
                if (viewArr3[1] != null) {
                    if (!mlcVar.G) {
                        mlcVar.H();
                    }
                    mlcVar.h.put(mlcVar.f[1], viewArr3[1]);
                    mlcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                mlcVar.y = false;
                mlcVar.J = false;
                clc clcVar2 = mlcVar.N;
                if (clcVar2 != null) {
                    clcVar2.setEnabled(true);
                }
                mlcVar.y(false);
                mlcVar.v();
                mlcVar.K.e();
                break;
            case 2:
                mlcVar.x = null;
                View[] viewArr4 = mlcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    mlcVar.removeView(view);
                    viewArr4[1] = null;
                }
                mlcVar.y = false;
                clc clcVar3 = mlcVar.N;
                if (clcVar3 != null) {
                    clcVar3.setEnabled(true);
                    clc clcVar4 = mlcVar.N;
                    clcVar4.K = false;
                    clcVar4.a = 1.0f;
                    clcVar4.w.k1();
                    mlcVar.N.invalidate();
                    break;
                }
                break;
            default:
                mlcVar.x = null;
                View[] viewArr5 = mlcVar.e;
                if (viewArr5[1] != null) {
                    if (!mlcVar.G) {
                        mlcVar.H();
                    }
                    mlcVar.h.put(mlcVar.f[1], viewArr5[1]);
                    mlcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                mlcVar.y = false;
                mlcVar.J = false;
                clc clcVar5 = mlcVar.N;
                if (clcVar5 != null) {
                    clcVar5.setEnabled(true);
                }
                mlcVar.y(false);
                mlcVar.v();
                mlcVar.K.e();
                break;
        }
    }
}
