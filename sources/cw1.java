// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw1 b;

    public /* synthetic */ cw1(iw1 iw1Var, byte b) {
        this.a = b;
        this.b = iw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jq5 jq5Var;
        jq5 jq5Var2;
        byte b = this.a;
        iw1 iw1Var = this.b;
        switch (b) {
            case 0:
                iw1Var.e = new SparseIntArray();
                kw1 kw1Var = iw1Var.G;
                n97 n97Var = (n97) kw1Var.getThemedDrawable("drawableMsgOut");
                iw1Var.t = n97Var;
                jq5Var = ((e) kw1Var).parentLayout;
                n97Var.J = jq5Var.getMessageDrawableOutStart();
                n97 n97Var2 = (n97) kw1Var.getThemedDrawable("drawableMsgOutMedia");
                iw1Var.u = n97Var2;
                jq5Var2 = ((e) kw1Var).parentLayout;
                n97Var2.J = jq5Var2.getMessageDrawableOutMediaStart();
                iw1Var.t.K = 0.0f;
                iw1Var.u.K = 0.0f;
                kw1Var.ed();
                iw1Var.u(0.0f);
                break;
            default:
                iw1Var.t.J = null;
                iw1Var.u.J = null;
                iw1Var.e = null;
                iw1Var.u(1.0f);
                break;
        }
    }
}
