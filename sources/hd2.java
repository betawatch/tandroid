// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td2 b;

    public /* synthetic */ hd2(td2 td2Var, byte b) {
        this.a = b;
        this.b = td2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean A2;
        switch (this.a) {
            case 0:
                nd2 nd2Var = this.b.hb;
                if (nd2Var != null) {
                    nd2Var.q();
                    break;
                }
                break;
            default:
                td2 td2Var = this.b;
                hd2 hd2Var = td2Var.Lb;
                ca7 ca7Var = td2Var.S5;
                if (ca7Var != null && (A2 = td2Var.A2(ca7Var)) != td2Var.j3) {
                    td2Var.j3 = A2;
                    if (A2) {
                        ca7 ca7Var2 = td2Var.S5;
                        td2Var.S5 = null;
                        td2Var.A3(ca7Var2, td2Var.K, td2Var.F, td2Var.E, td2Var.G, false);
                    } else {
                        am.g3(hd2Var, 1000L);
                        td2Var.ub = true;
                        int M = td2Var.d7 - am.M(91.0f);
                        td2Var.g3 = new StaticLayout(TextUtils.ellipsize(jh6.M0(2131753951, null), jwb.H2, M, TextUtils.TruncateAt.END), jwb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!td2Var.j3) {
                    RectF rectF = td2Var.e4;
                    td2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (td2Var.ub) {
                        am.g3(hd2Var, 1000L);
                        break;
                    }
                } else {
                    td2Var.invalidate();
                    td2Var.ub = false;
                    break;
                }
                break;
        }
    }
}
