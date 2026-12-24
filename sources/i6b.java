// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class i6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6b b;

    public /* synthetic */ i6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.l0 = false;
                break;
            case 1:
                k6bVar.l0 = false;
                break;
            case 2:
                k6bVar.Q.setVisibility(4);
                break;
            case 3:
                k6bVar.A0 = k6bVar.z0;
                k6bVar.d(k6bVar.c0);
                break;
            default:
                k6bVar.B0 = 1.0f;
                FrameLayout frameLayout = k6bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(k6bVar.B0);
                k6bVar.invalidate();
                break;
        }
    }
}
