// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class odb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qdb c;

    public /* synthetic */ odb(qdb qdbVar, boolean z, byte b) {
        this.a = b;
        this.c = qdbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qdb qdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    qdbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    qdbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        qdb qdbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    qdbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    qdbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
