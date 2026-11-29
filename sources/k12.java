// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ t12 c;

    public /* synthetic */ k12(t12 t12Var, boolean z, byte b) {
        this.a = b;
        this.c = t12Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int L;
        byte b = this.a;
        boolean z = this.b;
        t12 t12Var = this.c;
        switch (b) {
            case 0:
                o22 o22Var = t12Var.e;
                if (z) {
                    o22Var.u3.setVisibility(8);
                    L = hm.L(36.0f);
                } else {
                    o22Var.B3.setVisibility(8);
                    L = 0;
                }
                for (int i = 0; i < o22Var.u2.size(); i++) {
                    ((k32) o22Var.u2.valueAt(i)).setMeasureOffsetY(L);
                }
                if (t12Var.a == animator) {
                    t12Var.a = null;
                    break;
                }
                break;
            default:
                o22 o22Var2 = t12Var.e;
                o22Var2.y3 = z;
                if (!z) {
                    o22Var2.z3.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                o22 o22Var = this.c.e;
                if (this.b) {
                    o22Var.B3.setAlpha(0.0f);
                    o22Var.B3.setVisibility(0);
                    int L = hm.L(36.0f);
                    for (int i = 0; i < o22Var.u2.size(); i++) {
                        ((k32) o22Var.u2.valueAt(i)).setMeasureOffsetY(L);
                    }
                    break;
                } else {
                    o22Var.u3.setAlpha(0.0f);
                    o22Var.u3.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
