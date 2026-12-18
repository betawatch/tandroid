// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf2 b;

    public /* synthetic */ pe2(bf2 bf2Var, byte b) {
        this.a = b;
        this.b = bf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean A2;
        switch (this.a) {
            case 0:
                ve2 ve2Var = this.b.rb;
                if (ve2Var != null) {
                    ve2Var.r();
                    break;
                }
                break;
            default:
                bf2 bf2Var = this.b;
                pe2 pe2Var = bf2Var.Vb;
                ug7 ug7Var = bf2Var.W5;
                if (ug7Var != null && (A2 = bf2Var.A2(ug7Var)) != bf2Var.n3) {
                    bf2Var.n3 = A2;
                    if (A2) {
                        ug7 ug7Var2 = bf2Var.W5;
                        bf2Var.W5 = null;
                        bf2Var.D3(ug7Var2, bf2Var.N, bf2Var.I, bf2Var.H, bf2Var.J, false);
                    } else {
                        cm.g3(pe2Var, 1000L);
                        bf2Var.Eb = true;
                        int M = bf2Var.j7 - cm.M(91.0f);
                        bf2Var.k3 = new StaticLayout(TextUtils.ellipsize(on6.M0(2131753951, null), j6c.B2, M, TextUtils.TruncateAt.END), j6c.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!bf2Var.n3) {
                    RectF rectF = bf2Var.i4;
                    bf2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (bf2Var.Eb) {
                        cm.g3(pe2Var, 1000L);
                        break;
                    }
                } else {
                    bf2Var.invalidate();
                    bf2Var.Eb = false;
                    break;
                }
                break;
        }
    }
}
