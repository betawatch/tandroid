// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ mf6 c;

    public /* synthetic */ lf6(mf6 mf6Var, float f, byte b) {
        this.a = b;
        this.c = mf6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        mf6 mf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = mf6Var.f;
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
                mf6Var.s = f;
                textView.setTextColor(so2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = mf6Var.d;
                int v03 = yle.v0(null, yle.s6, false);
                int v04 = yle.v0(null, yle.h6, false);
                mf6Var.x = f;
                textView2.setTextColor(so2.f(f, v03, v04));
                break;
        }
    }
}
