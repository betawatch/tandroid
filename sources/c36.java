// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c36 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ c36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.postDelayed(new x26(sVar, (byte) 2), 1500L);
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
