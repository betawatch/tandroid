// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bd6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ cd6 c;

    public /* synthetic */ bd6(cd6 cd6Var, float f, byte b) {
        this.a = b;
        this.c = cd6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        cd6 cd6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = cd6Var.f;
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.n6, false);
                cd6Var.s = f;
                textView.setTextColor(qo2.f(f, x0, x02));
                break;
            default:
                TextView textView2 = cd6Var.d;
                int x03 = svb.x0(null, svb.y6, false);
                int x04 = svb.x0(null, svb.n6, false);
                cd6Var.x = f;
                textView2.setTextColor(qo2.f(f, x03, x04));
                break;
        }
    }
}
