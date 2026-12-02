// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
