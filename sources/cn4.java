// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn4 b;

    public /* synthetic */ cn4(gn4 gn4Var, byte b) {
        this.a = b;
        this.b = gn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ep7.f(pdc.t0).d(new lm4(this, (byte) 4));
                break;
            default:
                ep7.f(pdc.t0).d(new lm4(this, (byte) 5));
                break;
        }
    }
}
