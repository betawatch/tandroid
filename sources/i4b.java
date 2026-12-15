// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4b b;

    public /* synthetic */ i4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                l4bVar.l0 = false;
                break;
            case 1:
                l4bVar.l0 = false;
                break;
            case 2:
                l4bVar.Q.setVisibility(4);
                break;
            case 3:
                l4bVar.A0 = l4bVar.z0;
                l4bVar.d(l4bVar.c0);
                break;
            default:
                l4bVar.B0 = 1.0f;
                FrameLayout frameLayout = l4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(l4bVar.B0);
                l4bVar.invalidate();
                break;
        }
    }
}
