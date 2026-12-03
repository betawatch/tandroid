// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
