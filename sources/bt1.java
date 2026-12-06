// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ bt1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c12 c12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    gw1Var.ua.start();
                    break;
                }
                break;
            default:
                if (gw1Var.d3 == this && (c12Var = gw1Var.b1) != null && (frameLayout = gw1Var.c3) != null) {
                    c12Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
