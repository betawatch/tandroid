// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mdb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ odb c;

    public /* synthetic */ mdb(odb odbVar, boolean z, byte b) {
        this.a = b;
        this.c = odbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        odb odbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    odbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    odbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        odb odbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    odbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    odbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
