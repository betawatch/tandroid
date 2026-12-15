// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r4b b;

    public /* synthetic */ o4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.l0 = false;
                break;
            case 1:
                r4bVar.l0 = false;
                break;
            case 2:
                r4bVar.Q.setVisibility(4);
                break;
            case 3:
                r4bVar.A0 = r4bVar.z0;
                r4bVar.d(r4bVar.c0);
                break;
            default:
                r4bVar.B0 = 1.0f;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(r4bVar.B0);
                r4bVar.invalidate();
                break;
        }
    }
}
