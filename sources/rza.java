// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tza b;

    public /* synthetic */ rza(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.k0 = false;
                break;
            case 1:
                tzaVar.k0 = false;
                break;
            case 2:
                tzaVar.P.setVisibility(4);
                break;
            case 3:
                tzaVar.z0 = tzaVar.y0;
                tzaVar.d(tzaVar.b0);
                break;
            default:
                tzaVar.A0 = 1.0f;
                FrameLayout frameLayout = tzaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(tzaVar.A0);
                tzaVar.invalidate();
                break;
        }
    }
}
