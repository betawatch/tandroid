// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv1 b;

    public /* synthetic */ rv1(xv1 xv1Var, byte b) {
        this.a = b;
        this.b = xv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qm5 qm5Var;
        qm5 qm5Var2;
        byte b = this.a;
        xv1 xv1Var = this.b;
        switch (b) {
            case 0:
                xv1Var.e = new SparseIntArray();
                zv1 zv1Var = xv1Var.G;
                s57 s57Var = (s57) zv1Var.getThemedDrawable("drawableMsgOut");
                xv1Var.t = s57Var;
                qm5Var = ((e) zv1Var).parentLayout;
                s57Var.J = qm5Var.getMessageDrawableOutStart();
                s57 s57Var2 = (s57) zv1Var.getThemedDrawable("drawableMsgOutMedia");
                xv1Var.u = s57Var2;
                qm5Var2 = ((e) zv1Var).parentLayout;
                s57Var2.J = qm5Var2.getMessageDrawableOutMediaStart();
                xv1Var.t.K = 0.0f;
                xv1Var.u.K = 0.0f;
                zv1Var.dd();
                xv1Var.t(0.0f);
                break;
            default:
                xv1Var.t.J = null;
                xv1Var.u.J = null;
                xv1Var.e = null;
                xv1Var.t(1.0f);
                break;
        }
    }
}
