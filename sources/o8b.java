// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q8b c;

    public /* synthetic */ o8b(q8b q8bVar, boolean z, byte b) {
        this.a = b;
        this.c = q8bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q8b q8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q8bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    q8bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        q8b q8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    q8bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    q8bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
