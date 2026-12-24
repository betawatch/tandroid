// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si8 b;

    public /* synthetic */ qi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.s = null;
                break;
            default:
                si8Var.w = null;
                break;
        }
    }
}
