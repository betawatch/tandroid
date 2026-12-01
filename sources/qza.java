// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sza b;

    public /* synthetic */ qza(sza szaVar, byte b) {
        this.a = b;
        this.b = szaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sza szaVar = this.b;
        switch (b) {
            case 0:
                szaVar.k0 = false;
                break;
            case 1:
                szaVar.k0 = false;
                break;
            case 2:
                szaVar.P.setVisibility(4);
                break;
            case 3:
                szaVar.z0 = szaVar.y0;
                szaVar.d(szaVar.b0);
                break;
            default:
                szaVar.A0 = 1.0f;
                FrameLayout frameLayout = szaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(szaVar.A0);
                szaVar.invalidate();
                break;
        }
    }
}
