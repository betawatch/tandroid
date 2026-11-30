// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5b b;

    public /* synthetic */ n5b(o5b o5bVar, byte b) {
        this.a = b;
        this.b = o5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                o5bVar.s.setVisibility(8);
                break;
            case 1:
                o5bVar.s.setVisibility(8);
                break;
            default:
                o5bVar.s.setVisibility(8);
                break;
        }
    }
}
