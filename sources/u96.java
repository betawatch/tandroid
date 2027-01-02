// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u96 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ v96 c;

    public /* synthetic */ u96(v96 v96Var, float f, byte b) {
        this.a = b;
        this.c = v96Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        v96 v96Var = this.c;
        switch (b) {
            case 0:
                TextView textView = v96Var.f;
                int v0 = eve.v0(null, eve.s6, false);
                int v02 = eve.v0(null, eve.h6, false);
                v96Var.s = f;
                textView.setTextColor(im2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = v96Var.d;
                int v03 = eve.v0(null, eve.s6, false);
                int v04 = eve.v0(null, eve.h6, false);
                v96Var.x = f;
                textView2.setTextColor(im2.f(f, v03, v04));
                break;
        }
    }
}
