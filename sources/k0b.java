// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;

    public /* synthetic */ k0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.k0 = false;
                break;
            case 1:
                m0bVar.k0 = false;
                break;
            case 2:
                m0bVar.P.setVisibility(4);
                break;
            case 3:
                m0bVar.z0 = m0bVar.y0;
                m0bVar.d(m0bVar.b0);
                break;
            default:
                m0bVar.A0 = 1.0f;
                FrameLayout frameLayout = m0bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(m0bVar.A0);
                m0bVar.invalidate();
                break;
        }
    }
}
