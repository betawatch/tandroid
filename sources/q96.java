// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q96 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r96 c;

    public /* synthetic */ q96(r96 r96Var, float f, byte b) {
        this.a = b;
        this.c = r96Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        r96 r96Var = this.c;
        switch (b) {
            case 0:
                TextView textView = r96Var.f;
                int w0 = pqb.w0(null, pqb.y6, false);
                int w02 = pqb.w0(null, pqb.n6, false);
                r96Var.s = f;
                textView.setTextColor(en2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = r96Var.d;
                int w03 = pqb.w0(null, pqb.y6, false);
                int w04 = pqb.w0(null, pqb.n6, false);
                r96Var.x = f;
                textView2.setTextColor(en2.f(f, w03, w04));
                break;
        }
    }
}
