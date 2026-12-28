// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv1 b;

    public /* synthetic */ tv1(wv1 wv1Var, byte b) {
        this.a = b;
        this.b = wv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jr5 jr5Var;
        jr5 jr5Var2;
        byte b = this.a;
        wv1 wv1Var = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = wv1Var.B;
                wv1Var.e = new SparseIntArray();
                if (wv1Var.a.isEmpty()) {
                    wv1Var.n = true;
                    wv1Var.n();
                    wv1Var.o();
                }
                x97 x97Var = (x97) yv1Var.getThemedDrawable("drawableMsgOut");
                wv1Var.o = x97Var;
                jr5Var = ((e) yv1Var).parentLayout;
                x97Var.J = jr5Var.getMessageDrawableOutStart();
                x97 x97Var2 = (x97) yv1Var.getThemedDrawable("drawableMsgOutMedia");
                wv1Var.p = x97Var2;
                jr5Var2 = ((e) yv1Var).parentLayout;
                x97Var2.J = jr5Var2.getMessageDrawableOutMediaStart();
                wv1Var.o.K = 0.0f;
                wv1Var.p.K = 0.0f;
                yv1Var.vd();
                wv1Var.v(0.0f);
                break;
            default:
                wv1Var.o.J = null;
                wv1Var.p.J = null;
                wv1Var.e = null;
                if (wv1Var.n) {
                    wv1Var.n = false;
                    wv1Var.a.clear();
                    wv1Var.b.clear();
                }
                wv1Var.v(1.0f);
                break;
        }
    }
}
