// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class oeb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                cfb cfbVar = qebVar.s0;
                cfbVar.Y = 0.0f;
                cfbVar.V();
                break;
            default:
                cfb cfbVar2 = qebVar.s0;
                cfbVar2.X = 0.0f;
                cfbVar2.a0 = 0.0f;
                cfbVar2.V();
                break;
        }
    }
}
