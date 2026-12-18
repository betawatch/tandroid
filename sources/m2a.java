// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n2a b;

    public /* synthetic */ m2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                if (n2aVar.h != null) {
                    n2aVar.h = null;
                    n2aVar.e = 0.0f;
                    n2aVar.g();
                    n2aVar.n.e();
                    ao3 ao3Var = n2aVar.a;
                    if (ao3Var != null) {
                        ao3Var.onPause();
                        n2aVar.a.onFragmentDestroy();
                        n2aVar.removeAllViews();
                        n2aVar.a = null;
                        v18.e().k(v18.w4, new Object[0]);
                    }
                    n2aVar.d(false);
                    break;
                }
                break;
            default:
                if (n2aVar.h != null) {
                    n2aVar.h = null;
                    n2aVar.d(true);
                    break;
                }
                break;
        }
    }
}
