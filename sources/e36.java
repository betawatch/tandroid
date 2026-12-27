// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e36 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ e36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.postDelayed(new z26(sVar, (byte) 2), 1500L);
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
