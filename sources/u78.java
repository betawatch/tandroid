// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ u78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.K = null;
                v78Var.f.f(new a58(this, (byte) 1));
                break;
            default:
                v78Var.f.f(new a58(this, (byte) 2));
                break;
        }
    }
}
