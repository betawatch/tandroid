// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        wn5 wn5Var;
        wn5 wn5Var2;
        byte b = this.a;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                mv1Var.e = new SparseIntArray();
                ov1 ov1Var = mv1Var.G;
                y67 y67Var = (y67) ov1Var.getThemedDrawable("drawableMsgOut");
                mv1Var.t = y67Var;
                wn5Var = ((e) ov1Var).parentLayout;
                y67Var.J = wn5Var.getMessageDrawableOutStart();
                y67 y67Var2 = (y67) ov1Var.getThemedDrawable("drawableMsgOutMedia");
                mv1Var.u = y67Var2;
                wn5Var2 = ((e) ov1Var).parentLayout;
                y67Var2.J = wn5Var2.getMessageDrawableOutMediaStart();
                mv1Var.t.K = 0.0f;
                mv1Var.u.K = 0.0f;
                ov1Var.bd();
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
