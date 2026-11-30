// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f6b c;

    public /* synthetic */ d6b(f6b f6bVar, boolean z, byte b) {
        this.a = b;
        this.c = f6bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f6b f6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    f6bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    f6bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        f6b f6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    f6bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    f6bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
