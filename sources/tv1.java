// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ tv1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qo5 qo5Var;
        qo5 qo5Var2;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = new SparseIntArray();
                bw1 bw1Var = zv1Var.G;
                r77 r77Var = (r77) bw1Var.getThemedDrawable("drawableMsgOut");
                zv1Var.t = r77Var;
                qo5Var = ((e) bw1Var).parentLayout;
                r77Var.J = qo5Var.getMessageDrawableOutStart();
                r77 r77Var2 = (r77) bw1Var.getThemedDrawable("drawableMsgOutMedia");
                zv1Var.u = r77Var2;
                qo5Var2 = ((e) bw1Var).parentLayout;
                r77Var2.J = qo5Var2.getMessageDrawableOutMediaStart();
                zv1Var.t.K = 0.0f;
                zv1Var.u.K = 0.0f;
                bw1Var.cd();
                zv1Var.t(0.0f);
                break;
            default:
                zv1Var.t.J = null;
                zv1Var.u.J = null;
                zv1Var.e = null;
                zv1Var.t(1.0f);
                break;
        }
    }
}
