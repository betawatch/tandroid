// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lrc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mrc b;

    public /* synthetic */ lrc(mrc mrcVar, byte b) {
        this.a = b;
        this.b = mrcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mrc mrcVar = this.b;
        switch (b) {
            case 0:
                mrcVar.b.setVisibility(8);
                break;
            default:
                mrcVar.c.setVisibility(8);
                break;
        }
    }
}
