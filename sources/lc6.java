// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lc6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ mc6 c;

    public /* synthetic */ lc6(mc6 mc6Var, float f, byte b) {
        this.a = b;
        this.c = mc6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        mc6 mc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = mc6Var.f;
                int w0 = xtb.w0(null, xtb.y6, false);
                int w02 = xtb.w0(null, xtb.n6, false);
                mc6Var.s = f;
                textView.setTextColor(lo2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = mc6Var.d;
                int w03 = xtb.w0(null, xtb.y6, false);
                int w04 = xtb.w0(null, xtb.n6, false);
                mc6Var.x = f;
                textView2.setTextColor(lo2.f(f, w03, w04));
                break;
        }
    }
}
