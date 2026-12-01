// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jsc b;

    public /* synthetic */ hsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.r = 0;
                jscVar.invalidate();
                break;
            default:
                jscVar.s = 0;
                jscVar.invalidate();
                break;
        }
    }
}
