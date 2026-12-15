// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class idb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kdb c;

    public /* synthetic */ idb(kdb kdbVar, boolean z, byte b) {
        this.a = b;
        this.c = kdbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kdb kdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kdbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    kdbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        kdb kdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    kdbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    kdbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
