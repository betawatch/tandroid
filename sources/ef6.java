// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ef6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ff6 c;

    public /* synthetic */ ef6(ff6 ff6Var, float f, byte b) {
        this.a = b;
        this.c = ff6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ff6 ff6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ff6Var.f;
                int v0 = eyb.v0(null, eyb.s6, false);
                int v02 = eyb.v0(null, eyb.h6, false);
                ff6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = ff6Var.d;
                int v03 = eyb.v0(null, eyb.s6, false);
                int v04 = eyb.v0(null, eyb.h6, false);
                ff6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                break;
        }
    }
}
