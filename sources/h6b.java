// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j6b c;

    public /* synthetic */ h6b(j6b j6bVar, boolean z, byte b) {
        this.a = b;
        this.c = j6bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j6b j6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j6bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    j6bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        j6b j6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    j6bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    j6bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
