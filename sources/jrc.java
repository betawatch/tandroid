// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jrc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ krc b;

    public /* synthetic */ jrc(krc krcVar, byte b) {
        this.a = b;
        this.b = krcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        krc krcVar = this.b;
        switch (b) {
            case 0:
                krcVar.b.setVisibility(8);
                break;
            default:
                krcVar.c.setVisibility(8);
                break;
        }
    }
}
