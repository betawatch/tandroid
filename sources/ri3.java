// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ri3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si3 b;

    public /* synthetic */ ri3(si3 si3Var, byte b) {
        this.a = b;
        this.b = si3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si3 si3Var = this.b;
        switch (b) {
            case 0:
                mk3 mk3Var = si3Var.c0;
                ValueAnimator valueAnimator = mk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                mk3Var.l0 = null;
                break;
            default:
                si3Var.x = false;
                si3Var.invalidate();
                break;
        }
    }
}
