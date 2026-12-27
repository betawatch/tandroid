// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fne extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qne b;

    public /* synthetic */ fne(qne qneVar, byte b) {
        this.a = b;
        this.b = qneVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qne qneVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = qneVar.e;
                View[] viewArr2 = qneVar.e;
                if (viewArr[1] != null) {
                    qneVar.G();
                    qneVar.h.put(qneVar.f[1], viewArr2[1]);
                    qneVar.removeView(viewArr2[1]);
                    qneVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                qneVar.W = null;
                qneVar.w(true);
                gne gneVar = qneVar.Q;
                if (gneVar != null) {
                    gneVar.w.invalidate();
                    qneVar.Q.w.n1();
                    qneVar.Q.invalidate();
                }
                qneVar.t();
                qneVar.N.e();
                break;
            case 1:
                qneVar.x = null;
                View[] viewArr3 = qneVar.e;
                if (viewArr3[1] != null) {
                    if (!qneVar.J) {
                        qneVar.G();
                    }
                    qneVar.h.put(qneVar.f[1], viewArr3[1]);
                    qneVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                qneVar.y = false;
                qneVar.M = false;
                gne gneVar2 = qneVar.Q;
                if (gneVar2 != null) {
                    gneVar2.setEnabled(true);
                }
                qneVar.w(false);
                qneVar.t();
                qneVar.N.e();
                break;
            case 2:
                qneVar.x = null;
                View[] viewArr4 = qneVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    qneVar.removeView(view);
                    viewArr4[1] = null;
                }
                qneVar.y = false;
                gne gneVar3 = qneVar.Q;
                if (gneVar3 != null) {
                    gneVar3.setEnabled(true);
                    gne gneVar4 = qneVar.Q;
                    gneVar4.N = false;
                    gneVar4.a = 1.0f;
                    gneVar4.w.n1();
                    qneVar.Q.invalidate();
                    break;
                }
                break;
            default:
                qneVar.x = null;
                View[] viewArr5 = qneVar.e;
                if (viewArr5[1] != null) {
                    if (!qneVar.J) {
                        qneVar.G();
                    }
                    qneVar.h.put(qneVar.f[1], viewArr5[1]);
                    qneVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                qneVar.y = false;
                qneVar.M = false;
                gne gneVar5 = qneVar.Q;
                if (gneVar5 != null) {
                    gneVar5.setEnabled(true);
                }
                qneVar.w(false);
                qneVar.t();
                qneVar.N.e();
                break;
        }
    }
}
