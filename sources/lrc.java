// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
