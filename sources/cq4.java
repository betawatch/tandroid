// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq4 b;

    public /* synthetic */ cq4(gq4 gq4Var, byte b) {
        this.a = b;
        this.b = gq4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                xw7.f(znc.t0).d(new mn4(this, (byte) 5));
                break;
            default:
                xw7.f(znc.t0).d(new mn4(this, (byte) 6));
                break;
        }
    }
}
