// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7a b;

    public /* synthetic */ t7a(z7a z7aVar, byte b) {
        this.a = b;
        this.b = z7aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z7a z7aVar = this.b;
        switch (b) {
            case 0:
                z7aVar.b0 = null;
                break;
            case 1:
                z7aVar.Y = null;
                break;
            default:
                z7aVar.s0 = null;
                break;
        }
    }
}
