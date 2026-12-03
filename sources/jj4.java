// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public jj4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((uj4) z42Var.d).m0.e();
                break;
            default:
                ln4 ln4Var = z42Var.b;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                ((uj4) z42Var.d).b.removeView(ln4Var);
                break;
        }
    }

    public jj4(z42 z42Var, ad9 ad9Var) {
        this.b = z42Var;
    }
}
