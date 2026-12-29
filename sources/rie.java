// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rie extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tie c;

    public /* synthetic */ rie(tie tieVar, int i, byte b) {
        this.a = b;
        this.c = tieVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tie tieVar = this.c;
        switch (b) {
            case 0:
                tieVar.r = 0;
                tieVar.setBackgroundColor(i);
                tieVar.invalidate();
                break;
            default:
                tieVar.setBackgroundColor(i);
                tieVar.r = 0;
                tieVar.invalidate();
                break;
        }
    }
}
