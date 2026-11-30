// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av1 b;

    public /* synthetic */ uu1(av1 av1Var, byte b) {
        this.a = b;
        this.b = av1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl5 vl5Var;
        vl5 vl5Var2;
        byte b = this.a;
        av1 av1Var = this.b;
        switch (b) {
            case 0:
                av1Var.e = new SparseIntArray();
                cv1 cv1Var = av1Var.G;
                y47 y47Var = (y47) cv1Var.getThemedDrawable("drawableMsgOut");
                av1Var.t = y47Var;
                vl5Var = ((e) cv1Var).parentLayout;
                y47Var.J = vl5Var.getMessageDrawableOutStart();
                y47 y47Var2 = (y47) cv1Var.getThemedDrawable("drawableMsgOutMedia");
                av1Var.u = y47Var2;
                vl5Var2 = ((e) cv1Var).parentLayout;
                y47Var2.J = vl5Var2.getMessageDrawableOutMediaStart();
                av1Var.t.K = 0.0f;
                av1Var.u.K = 0.0f;
                cv1Var.bd();
                av1Var.t(0.0f);
                break;
            default:
                av1Var.t.J = null;
                av1Var.u.J = null;
                av1Var.e = null;
                av1Var.t(1.0f);
                break;
        }
    }
}
