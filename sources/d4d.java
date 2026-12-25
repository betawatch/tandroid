// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d4d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4d b;

    public /* synthetic */ d4d(o4d o4dVar, byte b) {
        this.a = b;
        this.b = o4dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4d o4dVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = o4dVar.e;
                View[] viewArr2 = o4dVar.e;
                if (viewArr[1] != null) {
                    o4dVar.G();
                    o4dVar.h.put(o4dVar.f[1], viewArr2[1]);
                    o4dVar.removeView(viewArr2[1]);
                    o4dVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                o4dVar.W = null;
                o4dVar.x(true);
                e4d e4dVar = o4dVar.Q;
                if (e4dVar != null) {
                    e4dVar.w.invalidate();
                    o4dVar.Q.w.n1();
                    o4dVar.Q.invalidate();
                }
                o4dVar.u();
                o4dVar.N.e();
                break;
            case 1:
                o4dVar.x = null;
                View[] viewArr3 = o4dVar.e;
                if (viewArr3[1] != null) {
                    if (!o4dVar.J) {
                        o4dVar.G();
                    }
                    o4dVar.h.put(o4dVar.f[1], viewArr3[1]);
                    o4dVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                o4dVar.y = false;
                o4dVar.M = false;
                e4d e4dVar2 = o4dVar.Q;
                if (e4dVar2 != null) {
                    e4dVar2.setEnabled(true);
                }
                o4dVar.x(false);
                o4dVar.u();
                o4dVar.N.e();
                break;
            case 2:
                o4dVar.x = null;
                View[] viewArr4 = o4dVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    o4dVar.removeView(view);
                    viewArr4[1] = null;
                }
                o4dVar.y = false;
                e4d e4dVar3 = o4dVar.Q;
                if (e4dVar3 != null) {
                    e4dVar3.setEnabled(true);
                    e4d e4dVar4 = o4dVar.Q;
                    e4dVar4.N = false;
                    e4dVar4.a = 1.0f;
                    e4dVar4.w.n1();
                    o4dVar.Q.invalidate();
                    break;
                }
                break;
            default:
                o4dVar.x = null;
                View[] viewArr5 = o4dVar.e;
                if (viewArr5[1] != null) {
                    if (!o4dVar.J) {
                        o4dVar.G();
                    }
                    o4dVar.h.put(o4dVar.f[1], viewArr5[1]);
                    o4dVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                o4dVar.y = false;
                o4dVar.M = false;
                e4d e4dVar5 = o4dVar.Q;
                if (e4dVar5 != null) {
                    e4dVar5.setEnabled(true);
                }
                o4dVar.x(false);
                o4dVar.u();
                o4dVar.N.e();
                break;
        }
    }
}
