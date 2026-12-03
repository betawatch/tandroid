// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8b b;

    public /* synthetic */ s8b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                t8bVar.s.setVisibility(8);
                break;
            case 1:
                t8bVar.s.setVisibility(8);
                break;
            default:
                t8bVar.s.setVisibility(8);
                break;
        }
    }
}
