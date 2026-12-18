// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e3d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3d b;

    public /* synthetic */ e3d(p3d p3dVar, byte b) {
        this.a = b;
        this.b = p3dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p3d p3dVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = p3dVar.e;
                View[] viewArr2 = p3dVar.e;
                if (viewArr[1] != null) {
                    p3dVar.G();
                    p3dVar.h.put(p3dVar.f[1], viewArr2[1]);
                    p3dVar.removeView(viewArr2[1]);
                    p3dVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                p3dVar.W = null;
                p3dVar.x(true);
                f3d f3dVar = p3dVar.Q;
                if (f3dVar != null) {
                    f3dVar.w.invalidate();
                    p3dVar.Q.w.m1();
                    p3dVar.Q.invalidate();
                }
                p3dVar.u();
                p3dVar.N.e();
                break;
            case 1:
                p3dVar.x = null;
                View[] viewArr3 = p3dVar.e;
                if (viewArr3[1] != null) {
                    if (!p3dVar.J) {
                        p3dVar.G();
                    }
                    p3dVar.h.put(p3dVar.f[1], viewArr3[1]);
                    p3dVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                p3dVar.y = false;
                p3dVar.M = false;
                f3d f3dVar2 = p3dVar.Q;
                if (f3dVar2 != null) {
                    f3dVar2.setEnabled(true);
                }
                p3dVar.x(false);
                p3dVar.u();
                p3dVar.N.e();
                break;
            case 2:
                p3dVar.x = null;
                View[] viewArr4 = p3dVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    p3dVar.removeView(view);
                    viewArr4[1] = null;
                }
                p3dVar.y = false;
                f3d f3dVar3 = p3dVar.Q;
                if (f3dVar3 != null) {
                    f3dVar3.setEnabled(true);
                    f3d f3dVar4 = p3dVar.Q;
                    f3dVar4.N = false;
                    f3dVar4.a = 1.0f;
                    f3dVar4.w.m1();
                    p3dVar.Q.invalidate();
                    break;
                }
                break;
            default:
                p3dVar.x = null;
                View[] viewArr5 = p3dVar.e;
                if (viewArr5[1] != null) {
                    if (!p3dVar.J) {
                        p3dVar.G();
                    }
                    p3dVar.h.put(p3dVar.f[1], viewArr5[1]);
                    p3dVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                p3dVar.y = false;
                p3dVar.M = false;
                f3d f3dVar5 = p3dVar.Q;
                if (f3dVar5 != null) {
                    f3dVar5.setEnabled(true);
                }
                p3dVar.x(false);
                p3dVar.u();
                p3dVar.N.e();
                break;
        }
    }
}
