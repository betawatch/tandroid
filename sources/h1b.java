// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h1b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j1b c;

    public /* synthetic */ h1b(j1b j1bVar, boolean z, byte b) {
        this.a = b;
        this.c = j1bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j1b j1bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j1bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    j1bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        j1b j1bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    j1bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    j1bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
