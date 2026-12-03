// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0b b;

    public /* synthetic */ j0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.k0 = false;
                break;
            case 1:
                l0bVar.k0 = false;
                break;
            case 2:
                l0bVar.P.setVisibility(4);
                break;
            case 3:
                l0bVar.z0 = l0bVar.y0;
                l0bVar.d(l0bVar.b0);
                break;
            default:
                l0bVar.A0 = 1.0f;
                FrameLayout frameLayout = l0bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(l0bVar.A0);
                l0bVar.invalidate();
                break;
        }
    }
}
