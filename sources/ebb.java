// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ebb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gbb c;

    public /* synthetic */ ebb(gbb gbbVar, boolean z, byte b) {
        this.a = b;
        this.c = gbbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gbb gbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    gbbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    gbbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        gbb gbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    gbbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    gbbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
