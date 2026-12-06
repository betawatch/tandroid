// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class di5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi5 b;

    public /* synthetic */ di5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                if (fi5Var.c0 == animator) {
                    fi5Var.c0 = null;
                    fi5Var.b();
                    break;
                }
                break;
            default:
                if (fi5Var.b0 == animator) {
                    fi5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ei5 ei5Var = this.b.a0;
                if (ei5Var != null) {
                    ((zh8) ei5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
