// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class cob extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eob b;

    public /* synthetic */ cob(eob eobVar, byte b) {
        this.a = b;
        this.b = eobVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eob eobVar = this.b;
        switch (b) {
            case 0:
                qob qobVar = eobVar.j0;
                qobVar.Y = 0.0f;
                qobVar.V();
                break;
            default:
                qob qobVar2 = eobVar.j0;
                qobVar2.X = 0.0f;
                qobVar2.a0 = 0.0f;
                qobVar2.V();
                break;
        }
    }
}
