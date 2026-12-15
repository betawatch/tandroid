// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9a b;

    public /* synthetic */ t9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                v9aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                v9aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                v9aVar.O = 0.0f;
                v9aVar.J = null;
                v9aVar.N = false;
                v9aVar.d(true, false);
                break;
        }
    }
}
