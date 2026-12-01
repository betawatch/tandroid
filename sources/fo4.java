// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo4 b;

    public /* synthetic */ fo4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                nr7.f(bgc.t0).d(new ql4(this, (byte) 5));
                break;
            default:
                nr7.f(bgc.t0).d(new ql4(this, (byte) 6));
                break;
        }
    }
}
