// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n36 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ n36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.postDelayed(new i36(sVar, (byte) 2), 1500L);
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
