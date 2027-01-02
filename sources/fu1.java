// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu1 b;

    public /* synthetic */ fu1(iu1 iu1Var, byte b) {
        this.a = b;
        this.b = iu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hm5 hm5Var;
        hm5 hm5Var2;
        byte b = this.a;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                ku1 ku1Var = iu1Var.B;
                iu1Var.e = new SparseIntArray();
                if (iu1Var.a.isEmpty()) {
                    iu1Var.n = true;
                    iu1Var.n();
                    iu1Var.o();
                }
                q47 q47Var = (q47) ku1Var.getThemedDrawable("drawableMsgOut");
                iu1Var.o = q47Var;
                hm5Var = ((e) ku1Var).parentLayout;
                q47Var.J = hm5Var.getMessageDrawableOutStart();
                q47 q47Var2 = (q47) ku1Var.getThemedDrawable("drawableMsgOutMedia");
                iu1Var.p = q47Var2;
                hm5Var2 = ((e) ku1Var).parentLayout;
                q47Var2.J = hm5Var2.getMessageDrawableOutMediaStart();
                iu1Var.o.K = 0.0f;
                iu1Var.p.K = 0.0f;
                ku1Var.xd();
                iu1Var.v(0.0f);
                break;
            default:
                iu1Var.o.J = null;
                iu1Var.p.J = null;
                iu1Var.e = null;
                if (iu1Var.n) {
                    iu1Var.n = false;
                    iu1Var.a.clear();
                    iu1Var.b.clear();
                }
                iu1Var.v(1.0f);
                break;
        }
    }
}
