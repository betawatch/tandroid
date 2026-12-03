// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mc6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ nc6 c;

    public /* synthetic */ mc6(nc6 nc6Var, float f, byte b) {
        this.a = b;
        this.c = nc6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        nc6 nc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = nc6Var.f;
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.n6, false);
                nc6Var.s = f;
                textView.setTextColor(mo2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = nc6Var.d;
                int w03 = wtb.w0(null, wtb.y6, false);
                int w04 = wtb.w0(null, wtb.n6, false);
                nc6Var.x = f;
                textView2.setTextColor(mo2.f(f, w03, w04));
                break;
        }
    }
}
