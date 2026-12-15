// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oac extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wac b;

    public /* synthetic */ oac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                if (wacVar.b0 == animator) {
                    wacVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (wacVar.k0 == animator) {
                    wacVar.k0 = null;
                }
                wacVar.b(1.0f);
                break;
            default:
                if (wacVar.K == animator) {
                    wacVar.K = null;
                    break;
                }
                break;
        }
    }
}
