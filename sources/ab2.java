// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ab2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb2 b;

    public /* synthetic */ ab2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean K2;
        switch (this.a) {
            case 0:
                gb2 gb2Var = this.b.Eb;
                if (gb2Var != null) {
                    gb2Var.z();
                    break;
                }
                break;
            default:
                nb2 nb2Var = this.b;
                ab2 ab2Var = nb2Var.jc;
                n57 n57Var = nb2Var.W5;
                if (n57Var != null && (K2 = nb2Var.K2(n57Var)) != nb2Var.n3) {
                    nb2Var.n3 = K2;
                    if (K2) {
                        n57 n57Var2 = nb2Var.W5;
                        nb2Var.W5 = null;
                        nb2Var.O3(n57Var2, nb2Var.N, nb2Var.I, nb2Var.H, nb2Var.J);
                    } else {
                        pm.i3(ab2Var, 1000L);
                        nb2Var.Sb = true;
                        int M = nb2Var.j7 - pm.M(91.0f);
                        nb2Var.k3 = new StaticLayout(TextUtils.ellipsize(md6.M0(2131753919, null), eve.B2, M, TextUtils.TruncateAt.END), eve.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!nb2Var.n3) {
                    RectF rectF = nb2Var.i4;
                    nb2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (nb2Var.Sb) {
                        pm.i3(ab2Var, 1000L);
                        break;
                    }
                } else {
                    nb2Var.invalidate();
                    nb2Var.Sb = false;
                    break;
                }
                break;
        }
    }
}
