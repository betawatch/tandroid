// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r8b c;

    public /* synthetic */ p8b(r8b r8bVar, boolean z, byte b) {
        this.a = b;
        this.c = r8bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r8b r8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r8bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    r8bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        r8b r8bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    r8bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    r8bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
