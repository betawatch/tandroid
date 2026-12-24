// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class blc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jlc b;

    public /* synthetic */ blc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                if (jlcVar.e0 == animator) {
                    jlcVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (jlcVar.n0 == animator) {
                    jlcVar.n0 = null;
                }
                jlcVar.b(1.0f);
                break;
            default:
                if (jlcVar.N == animator) {
                    jlcVar.N = null;
                    break;
                }
                break;
        }
    }
}
