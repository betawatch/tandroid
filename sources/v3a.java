// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3a b;

    public /* synthetic */ v3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                if (w3aVar.h != null) {
                    w3aVar.h = null;
                    w3aVar.e = 0.0f;
                    w3aVar.g();
                    w3aVar.n.e();
                    yo3 yo3Var = w3aVar.a;
                    if (yo3Var != null) {
                        yo3Var.onPause();
                        w3aVar.a.onFragmentDestroy();
                        w3aVar.removeAllViews();
                        w3aVar.a = null;
                        e38.e().k(e38.A4, new Object[0]);
                    }
                    w3aVar.d(false);
                    break;
                }
                break;
            default:
                if (w3aVar.h != null) {
                    w3aVar.h = null;
                    w3aVar.d(true);
                    break;
                }
                break;
        }
    }
}
