// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qt9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt9 b;

    public /* synthetic */ qt9(rt9 rt9Var, byte b) {
        this.a = b;
        this.b = rt9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rt9 rt9Var = this.b;
        switch (b) {
            case 0:
                if (rt9Var.h != null) {
                    rt9Var.h = null;
                    rt9Var.e = 0.0f;
                    rt9Var.g();
                    rt9Var.n.e();
                    wk3 wk3Var = rt9Var.a;
                    if (wk3Var != null) {
                        wk3Var.onPause();
                        rt9Var.a.onFragmentDestroy();
                        rt9Var.removeAllViews();
                        rt9Var.a = null;
                        yt7.e().k(yt7.w4, new Object[0]);
                    }
                    rt9Var.d(false);
                    break;
                }
                break;
            default:
                if (rt9Var.h != null) {
                    rt9Var.h = null;
                    rt9Var.d(true);
                    break;
                }
                break;
        }
    }
}
