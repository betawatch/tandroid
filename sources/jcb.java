// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lcb b;

    public /* synthetic */ jcb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                lcbVar.o0 = false;
                break;
            case 1:
                lcbVar.o0 = false;
                break;
            case 2:
                lcbVar.T.setVisibility(4);
                break;
            case 3:
                lcbVar.D0 = lcbVar.C0;
                lcbVar.d(lcbVar.f0);
                break;
            default:
                lcbVar.E0 = 1.0f;
                FrameLayout frameLayout = lcbVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(lcbVar.E0);
                lcbVar.invalidate();
                break;
        }
    }
}
