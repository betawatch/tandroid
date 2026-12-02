// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class thb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhb b;

    public /* synthetic */ thb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = 0.0f;
                hibVar.V();
                break;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = 0.0f;
                hibVar2.a0 = 0.0f;
                hibVar2.V();
                break;
        }
    }
}
