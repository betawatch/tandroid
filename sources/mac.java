// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mac extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uac b;

    public /* synthetic */ mac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                if (uacVar.b0 == animator) {
                    uacVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (uacVar.k0 == animator) {
                    uacVar.k0 = null;
                }
                uacVar.b(1.0f);
                break;
            default:
                if (uacVar.K == animator) {
                    uacVar.K = null;
                    break;
                }
                break;
        }
    }
}
