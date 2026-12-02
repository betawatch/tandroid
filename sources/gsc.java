// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
