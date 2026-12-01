// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsc b;

    public /* synthetic */ jsc(lsc lscVar, byte b) {
        this.a = b;
        this.b = lscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lsc lscVar = this.b;
        switch (b) {
            case 0:
                lscVar.r = 0;
                lscVar.invalidate();
                break;
            default:
                lscVar.s = 0;
                lscVar.invalidate();
                break;
        }
    }
}
