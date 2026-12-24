// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class geb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ieb b;

    public /* synthetic */ geb(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.o0 = false;
                break;
            case 1:
                iebVar.o0 = false;
                break;
            case 2:
                iebVar.T.setVisibility(4);
                break;
            case 3:
                iebVar.D0 = iebVar.C0;
                iebVar.d(iebVar.f0);
                break;
            default:
                iebVar.E0 = 1.0f;
                FrameLayout frameLayout = iebVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(iebVar.E0);
                iebVar.invalidate();
                break;
        }
    }
}
