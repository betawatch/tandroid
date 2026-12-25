// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3a b;

    public /* synthetic */ b3a(c3a c3aVar, byte b) {
        this.a = b;
        this.b = c3aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c3a c3aVar = this.b;
        switch (b) {
            case 0:
                if (c3aVar.h != null) {
                    c3aVar.h = null;
                    c3aVar.e = 0.0f;
                    c3aVar.g();
                    c3aVar.n.e();
                    dp3 dp3Var = c3aVar.a;
                    if (dp3Var != null) {
                        dp3Var.onPause();
                        c3aVar.a.onFragmentDestroy();
                        c3aVar.removeAllViews();
                        c3aVar.a = null;
                        v28.e().k(v28.A4, new Object[0]);
                    }
                    c3aVar.d(false);
                    break;
                }
                break;
            default:
                if (c3aVar.h != null) {
                    c3aVar.h = null;
                    c3aVar.d(true);
                    break;
                }
                break;
        }
    }
}
