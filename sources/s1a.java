// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s1a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1a b;

    public /* synthetic */ s1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.Y = null;
                break;
            case 1:
                y1aVar.V = null;
                break;
            default:
                y1aVar.p0 = null;
                break;
        }
    }
}
