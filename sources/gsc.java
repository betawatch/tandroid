// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hsc b;

    public /* synthetic */ gsc(hsc hscVar, byte b) {
        this.a = b;
        this.b = hscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hsc hscVar = this.b;
        switch (b) {
            case 0:
                hscVar.b.setVisibility(8);
                break;
            default:
                hscVar.c.setVisibility(8);
                break;
        }
    }
}
