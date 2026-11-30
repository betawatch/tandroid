// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oya b;

    public /* synthetic */ mya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                oyaVar.k0 = false;
                break;
            case 1:
                oyaVar.k0 = false;
                break;
            case 2:
                oyaVar.P.setVisibility(4);
                break;
            case 3:
                oyaVar.z0 = oyaVar.y0;
                oyaVar.d(oyaVar.b0);
                break;
            default:
                oyaVar.A0 = 1.0f;
                FrameLayout frameLayout = oyaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(oyaVar.A0);
                oyaVar.invalidate();
                break;
        }
    }
}
