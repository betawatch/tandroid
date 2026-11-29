// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mxa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxa b;

    public /* synthetic */ mxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                oxaVar.k0 = false;
                break;
            case 1:
                oxaVar.k0 = false;
                break;
            case 2:
                oxaVar.P.setVisibility(4);
                break;
            case 3:
                oxaVar.z0 = oxaVar.y0;
                oxaVar.d(oxaVar.b0);
                break;
            default:
                oxaVar.A0 = 1.0f;
                FrameLayout frameLayout = oxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(oxaVar.A0);
                oxaVar.invalidate();
                break;
        }
    }
}
