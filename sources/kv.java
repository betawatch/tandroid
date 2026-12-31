// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kv extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ kv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                pm.h3(new b1(this, (byte) 23));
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
