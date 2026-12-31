// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w34 c;

    public /* synthetic */ d24(w34 w34Var, boolean z, byte b) {
        this.a = b;
        this.c = w34Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w34 w34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w34Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    w34Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
