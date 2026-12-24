// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class enb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gnb c;

    public /* synthetic */ enb(gnb gnbVar, boolean z, byte b) {
        this.a = b;
        this.c = gnbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gnb gnbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    gnbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    gnbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        gnb gnbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    gnbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    gnbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
