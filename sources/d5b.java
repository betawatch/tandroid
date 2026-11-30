// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5b b;

    public /* synthetic */ d5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.E = 1.0f;
                e5bVar.invalidate();
                e5bVar.H = null;
                break;
            case 1:
                e5bVar.m(((Float) e5bVar.w.getAnimatedValue()).floatValue());
                e5bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                e5bVar.G = null;
                break;
        }
    }
}
