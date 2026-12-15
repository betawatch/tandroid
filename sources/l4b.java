// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4b b;

    public /* synthetic */ l4b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                o4bVar.l0 = false;
                break;
            case 1:
                o4bVar.l0 = false;
                break;
            case 2:
                o4bVar.Q.setVisibility(4);
                break;
            case 3:
                o4bVar.A0 = o4bVar.z0;
                o4bVar.d(o4bVar.c0);
                break;
            default:
                o4bVar.B0 = 1.0f;
                FrameLayout frameLayout = o4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(o4bVar.B0);
                o4bVar.invalidate();
                break;
        }
    }
}
