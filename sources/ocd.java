// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ocd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcd b;

    public /* synthetic */ ocd(pcd pcdVar, byte b) {
        this.a = b;
        this.b = pcdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pcd pcdVar = this.b;
        switch (b) {
            case 0:
                pcdVar.E = null;
                break;
            default:
                pcdVar.E = null;
                break;
        }
    }
}
