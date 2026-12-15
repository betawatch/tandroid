// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class emb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmb b;

    public /* synthetic */ emb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                smb smbVar = gmbVar.j0;
                smbVar.Y = 0.0f;
                smbVar.V();
                break;
            default:
                smb smbVar2 = gmbVar.j0;
                smbVar2.X = 0.0f;
                smbVar2.a0 = 0.0f;
                smbVar2.V();
                break;
        }
    }
}
