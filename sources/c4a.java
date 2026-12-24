// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c4a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d4a b;

    public /* synthetic */ c4a(d4a d4aVar, byte b) {
        this.a = b;
        this.b = d4aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d4a d4aVar = this.b;
        switch (b) {
            case 0:
                if (d4aVar.h != null) {
                    d4aVar.h = null;
                    d4aVar.e = 0.0f;
                    d4aVar.g();
                    d4aVar.n.e();
                    fp3 fp3Var = d4aVar.a;
                    if (fp3Var != null) {
                        fp3Var.onPause();
                        d4aVar.a.onFragmentDestroy();
                        d4aVar.removeAllViews();
                        d4aVar.a = null;
                        j38.e().k(j38.A4, new Object[0]);
                    }
                    d4aVar.d(false);
                    break;
                }
                break;
            default:
                if (d4aVar.h != null) {
                    d4aVar.h = null;
                    d4aVar.d(true);
                    break;
                }
                break;
        }
    }
}
