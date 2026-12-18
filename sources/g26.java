// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ g26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.postDelayed(new b26(sVar, (byte) 2), 1500L);
                break;
            default:
                if (animator == sVar.h0) {
                    sVar.v();
                    sVar.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
