// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ldb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ndb c;

    public /* synthetic */ ldb(ndb ndbVar, boolean z, byte b) {
        this.a = b;
        this.c = ndbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ndb ndbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ndbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    ndbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ndb ndbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ndbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    ndbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
