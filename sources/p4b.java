// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r4b b;

    public /* synthetic */ p4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.o0 = false;
                break;
            case 1:
                r4bVar.o0 = false;
                break;
            case 2:
                r4bVar.T.setVisibility(4);
                break;
            case 3:
                r4bVar.D0 = r4bVar.C0;
                r4bVar.d(r4bVar.f0);
                break;
            default:
                r4bVar.E0 = 1.0f;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(r4bVar.E0);
                r4bVar.invalidate();
                break;
        }
    }
}
