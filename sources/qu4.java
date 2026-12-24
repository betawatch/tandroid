// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru4 b;

    public /* synthetic */ qu4(ru4 ru4Var, byte b) {
        this.a = b;
        this.b = ru4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ru4 ru4Var = this.b;
        switch (b) {
            case 0:
                xw7.f(ru4Var.r.a).j(ru4Var.f);
                ru4Var.requestLayout();
                break;
            default:
                ru4Var.d = null;
                ru4Var.a = null;
                ru4Var.b = false;
                break;
        }
    }
}
