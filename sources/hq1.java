// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ hq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w02 w02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.e3 == this && (w02Var = zv1Var.c1) != null && (frameLayout = zv1Var.d3) != null) {
                    w02Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = zv1Var.za;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zv1Var.za.start();
                    break;
                }
                break;
        }
    }
}
