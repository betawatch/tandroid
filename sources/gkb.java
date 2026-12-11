// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class gkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikb b;

    public /* synthetic */ gkb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                ukb ukbVar = ikbVar.i0;
                ukbVar.Y = 0.0f;
                ukbVar.V();
                break;
            default:
                ukb ukbVar2 = ikbVar.i0;
                ukbVar2.X = 0.0f;
                ukbVar2.a0 = 0.0f;
                ukbVar2.V();
                break;
        }
    }
}
