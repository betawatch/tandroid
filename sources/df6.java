// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class df6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ef6 c;

    public /* synthetic */ df6(ef6 ef6Var, float f, byte b) {
        this.a = b;
        this.c = ef6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ef6 ef6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ef6Var.f;
                int v0 = cyb.v0(null, cyb.s6, false);
                int v02 = cyb.v0(null, cyb.h6, false);
                ef6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = ef6Var.d;
                int v03 = cyb.v0(null, cyb.s6, false);
                int v04 = cyb.v0(null, cyb.h6, false);
                ef6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                break;
        }
    }
}
