// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b3b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ b3b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.l0 = false;
                break;
            case 1:
                d3bVar.l0 = false;
                break;
            case 2:
                d3bVar.Q.setVisibility(4);
                break;
            case 3:
                d3bVar.A0 = d3bVar.z0;
                d3bVar.d(d3bVar.c0);
                break;
            default:
                d3bVar.B0 = 1.0f;
                FrameLayout frameLayout = d3bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(d3bVar.B0);
                d3bVar.invalidate();
                break;
        }
    }
}
