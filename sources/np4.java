// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class np4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    public /* synthetic */ np4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.a.c(false, true);
                break;
            default:
                tp4Var.y = null;
                break;
        }
    }
}
