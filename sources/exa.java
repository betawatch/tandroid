// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class exa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxa b;

    public /* synthetic */ exa(gxa gxaVar, byte b) {
        this.a = b;
        this.b = gxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gxa gxaVar = this.b;
        switch (b) {
            case 0:
                gxaVar.k0 = false;
                break;
            case 1:
                gxaVar.k0 = false;
                break;
            case 2:
                gxaVar.P.setVisibility(4);
                break;
            case 3:
                gxaVar.z0 = gxaVar.y0;
                gxaVar.d(gxaVar.b0);
                break;
            default:
                gxaVar.A0 = 1.0f;
                FrameLayout frameLayout = gxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(gxaVar.A0);
                gxaVar.invalidate();
                break;
        }
    }
}
