// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o02 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x02 c;

    public /* synthetic */ o02(x02 x02Var, boolean z, byte b) {
        this.a = b;
        this.c = x02Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        x02 x02Var = this.c;
        switch (b) {
            case 0:
                s12 s12Var = x02Var.e;
                if (z) {
                    s12Var.u3.setVisibility(8);
                    M = hl.M(36.0f);
                } else {
                    s12Var.B3.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < s12Var.u2.size(); i++) {
                    ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
                }
                if (x02Var.a == animator) {
                    x02Var.a = null;
                    break;
                }
                break;
            default:
                s12 s12Var2 = x02Var.e;
                s12Var2.y3 = z;
                if (!z) {
                    s12Var2.z3.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                s12 s12Var = this.c.e;
                if (this.b) {
                    s12Var.B3.setAlpha(0.0f);
                    s12Var.B3.setVisibility(0);
                    int M = hl.M(36.0f);
                    for (int i = 0; i < s12Var.u2.size(); i++) {
                        ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    s12Var.u3.setAlpha(0.0f);
                    s12Var.u3.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
