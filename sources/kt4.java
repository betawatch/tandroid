// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt4 b;

    public /* synthetic */ kt4(lt4 lt4Var, byte b) {
        this.a = b;
        this.b = lt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lt4 lt4Var = this.b;
        switch (b) {
            case 0:
                ds7.f(lt4Var.r.a).j(lt4Var.f);
                lt4Var.requestLayout();
                break;
            default:
                lt4Var.d = null;
                lt4Var.a = null;
                lt4Var.b = false;
                break;
        }
    }
}
