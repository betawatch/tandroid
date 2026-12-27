// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ll6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ml6 c;

    public /* synthetic */ ll6(ml6 ml6Var, float f, byte b) {
        this.a = b;
        this.c = ml6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ml6 ml6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ml6Var.f;
                int v0 = fqd.v0(null, fqd.s6, false);
                int v02 = fqd.v0(null, fqd.h6, false);
                ml6Var.s = f;
                textView.setTextColor(fr2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = ml6Var.d;
                int v03 = fqd.v0(null, fqd.s6, false);
                int v04 = fqd.v0(null, fqd.h6, false);
                ml6Var.x = f;
                textView2.setTextColor(fr2.f(f, v03, v04));
                break;
        }
    }
}
