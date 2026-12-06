// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hqc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tqc b;

    public /* synthetic */ hqc(tqc tqcVar, byte b) {
        this.a = b;
        this.b = tqcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tqc tqcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = tqcVar.e;
                View[] viewArr2 = tqcVar.e;
                if (viewArr[1] != null) {
                    tqcVar.G();
                    tqcVar.h.put(tqcVar.f[1], viewArr2[1]);
                    tqcVar.removeView(viewArr2[1]);
                    tqcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                tqcVar.T = null;
                tqcVar.x(true);
                iqc iqcVar = tqcVar.N;
                if (iqcVar != null) {
                    iqcVar.w.invalidate();
                    tqcVar.N.w.m1();
                    tqcVar.N.invalidate();
                }
                tqcVar.t();
                tqcVar.K.e();
                break;
            case 1:
                tqcVar.x = null;
                View[] viewArr3 = tqcVar.e;
                if (viewArr3[1] != null) {
                    if (!tqcVar.G) {
                        tqcVar.G();
                    }
                    tqcVar.h.put(tqcVar.f[1], viewArr3[1]);
                    tqcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                tqcVar.y = false;
                tqcVar.J = false;
                iqc iqcVar2 = tqcVar.N;
                if (iqcVar2 != null) {
                    iqcVar2.setEnabled(true);
                }
                tqcVar.x(false);
                tqcVar.t();
                tqcVar.K.e();
                break;
            case 2:
                tqcVar.x = null;
                View[] viewArr4 = tqcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    tqcVar.removeView(view);
                    viewArr4[1] = null;
                }
                tqcVar.y = false;
                iqc iqcVar3 = tqcVar.N;
                if (iqcVar3 != null) {
                    iqcVar3.setEnabled(true);
                    iqc iqcVar4 = tqcVar.N;
                    iqcVar4.K = false;
                    iqcVar4.a = 1.0f;
                    iqcVar4.w.m1();
                    tqcVar.N.invalidate();
                    break;
                }
                break;
            default:
                tqcVar.x = null;
                View[] viewArr5 = tqcVar.e;
                if (viewArr5[1] != null) {
                    if (!tqcVar.G) {
                        tqcVar.G();
                    }
                    tqcVar.h.put(tqcVar.f[1], viewArr5[1]);
                    tqcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                tqcVar.y = false;
                tqcVar.J = false;
                iqc iqcVar5 = tqcVar.N;
                if (iqcVar5 != null) {
                    iqcVar5.setEnabled(true);
                }
                tqcVar.x(false);
                tqcVar.t();
                tqcVar.K.e();
                break;
        }
    }
}
