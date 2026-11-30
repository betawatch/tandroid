// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jz7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz7 b;

    public /* synthetic */ jz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.K = null;
                kz7Var.f.f(new vi7(this, (byte) 18));
                break;
            default:
                kz7Var.f.f(new vi7(this, (byte) 19));
                break;
        }
    }
}
