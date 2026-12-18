// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class glb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ilb c;

    public /* synthetic */ glb(ilb ilbVar, boolean z, byte b) {
        this.a = b;
        this.c = ilbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ilb ilbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ilbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    ilbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ilb ilbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ilbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    ilbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
