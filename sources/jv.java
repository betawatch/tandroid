// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jv extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ jv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                nm.h3(new b1(this, (byte) 23));
                break;
            default:
                l lVar = this.b;
                Runnable runnable = lVar.e0;
                if (runnable != null) {
                    runnable.run();
                    lVar.e0 = null;
                    break;
                }
                break;
        }
    }
}
