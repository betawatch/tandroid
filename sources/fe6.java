// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fe6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ge6 c;

    public /* synthetic */ fe6(ge6 ge6Var, float f, byte b) {
        this.a = b;
        this.c = ge6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ge6 ge6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ge6Var.f;
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.n6, false);
                ge6Var.s = f;
                textView.setTextColor(vo2.f(f, x0, x02));
                break;
            default:
                TextView textView2 = ge6Var.d;
                int x03 = jwb.x0(null, jwb.y6, false);
                int x04 = jwb.x0(null, jwb.n6, false);
                ge6Var.x = f;
                textView2.setTextColor(vo2.f(f, x03, x04));
                break;
        }
    }
}
