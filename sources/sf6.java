// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ tf6 c;

    public /* synthetic */ sf6(tf6 tf6Var, float f, byte b) {
        this.a = b;
        this.c = tf6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        tf6 tf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = tf6Var.f;
                int v0 = p0c.v0(null, p0c.s6, false);
                int v02 = p0c.v0(null, p0c.h6, false);
                tf6Var.s = f;
                textView.setTextColor(fp2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = tf6Var.d;
                int v03 = p0c.v0(null, p0c.s6, false);
                int v04 = p0c.v0(null, p0c.h6, false);
                tf6Var.x = f;
                textView2.setTextColor(fp2.f(f, v03, v04));
                break;
        }
    }
}
