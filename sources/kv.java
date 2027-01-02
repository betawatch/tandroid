// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
