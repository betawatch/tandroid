// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ cf6 c;

    public /* synthetic */ bf6(cf6 cf6Var, float f, byte b) {
        this.a = b;
        this.c = cf6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        cf6 cf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = cf6Var.f;
                int v0 = vxb.v0(null, vxb.s6, false);
                int v02 = vxb.v0(null, vxb.h6, false);
                cf6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = cf6Var.d;
                int v03 = vxb.v0(null, vxb.s6, false);
                int v04 = vxb.v0(null, vxb.h6, false);
                cf6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                break;
        }
    }
}
