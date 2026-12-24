// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lfb c;

    public /* synthetic */ jfb(lfb lfbVar, boolean z, byte b) {
        this.a = b;
        this.c = lfbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lfb lfbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    lfbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    lfbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        lfb lfbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    lfbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    lfbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
