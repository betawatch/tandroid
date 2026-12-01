// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv1 b;

    public /* synthetic */ gv1(mv1 mv1Var, byte b) {
        this.a = b;
        this.b = mv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xn5 xn5Var;
        xn5 xn5Var2;
        byte b = this.a;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                mv1Var.e = new SparseIntArray();
                ov1 ov1Var = mv1Var.G;
                z67 z67Var = (z67) ov1Var.getThemedDrawable("drawableMsgOut");
                mv1Var.t = z67Var;
                xn5Var = ((e) ov1Var).parentLayout;
                z67Var.J = xn5Var.getMessageDrawableOutStart();
                z67 z67Var2 = (z67) ov1Var.getThemedDrawable("drawableMsgOutMedia");
                mv1Var.u = z67Var2;
                xn5Var2 = ((e) ov1Var).parentLayout;
                z67Var2.J = xn5Var2.getMessageDrawableOutMediaStart();
                mv1Var.t.K = 0.0f;
                mv1Var.u.K = 0.0f;
                ov1Var.ad();
                mv1Var.t(0.0f);
                break;
            default:
                mv1Var.t.J = null;
                mv1Var.u.J = null;
                mv1Var.e = null;
                mv1Var.t(1.0f);
                break;
        }
    }
}
