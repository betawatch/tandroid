// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o5d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5d b;

    public /* synthetic */ o5d(z5d z5dVar, byte b) {
        this.a = b;
        this.b = z5dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z5d z5dVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = z5dVar.e;
                View[] viewArr2 = z5dVar.e;
                if (viewArr[1] != null) {
                    z5dVar.G();
                    z5dVar.h.put(z5dVar.f[1], viewArr2[1]);
                    z5dVar.removeView(viewArr2[1]);
                    z5dVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                z5dVar.W = null;
                z5dVar.x(true);
                p5d p5dVar = z5dVar.Q;
                if (p5dVar != null) {
                    p5dVar.w.invalidate();
                    z5dVar.Q.w.n1();
                    z5dVar.Q.invalidate();
                }
                z5dVar.u();
                z5dVar.N.e();
                break;
            case 1:
                z5dVar.x = null;
                View[] viewArr3 = z5dVar.e;
                if (viewArr3[1] != null) {
                    if (!z5dVar.J) {
                        z5dVar.G();
                    }
                    z5dVar.h.put(z5dVar.f[1], viewArr3[1]);
                    z5dVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                z5dVar.y = false;
                z5dVar.M = false;
                p5d p5dVar2 = z5dVar.Q;
                if (p5dVar2 != null) {
                    p5dVar2.setEnabled(true);
                }
                z5dVar.x(false);
                z5dVar.u();
                z5dVar.N.e();
                break;
            case 2:
                z5dVar.x = null;
                View[] viewArr4 = z5dVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    z5dVar.removeView(view);
                    viewArr4[1] = null;
                }
                z5dVar.y = false;
                p5d p5dVar3 = z5dVar.Q;
                if (p5dVar3 != null) {
                    p5dVar3.setEnabled(true);
                    p5d p5dVar4 = z5dVar.Q;
                    p5dVar4.N = false;
                    p5dVar4.a = 1.0f;
                    p5dVar4.w.n1();
                    z5dVar.Q.invalidate();
                    break;
                }
                break;
            default:
                z5dVar.x = null;
                View[] viewArr5 = z5dVar.e;
                if (viewArr5[1] != null) {
                    if (!z5dVar.J) {
                        z5dVar.G();
                    }
                    z5dVar.h.put(z5dVar.f[1], viewArr5[1]);
                    z5dVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                z5dVar.y = false;
                z5dVar.M = false;
                p5d p5dVar5 = z5dVar.Q;
                if (p5dVar5 != null) {
                    p5dVar5.setEnabled(true);
                }
                z5dVar.x(false);
                z5dVar.u();
                z5dVar.N.e();
                break;
        }
    }
}
