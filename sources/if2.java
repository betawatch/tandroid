// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class if2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf2 b;

    public /* synthetic */ if2(vf2 vf2Var, byte b) {
        this.a = b;
        this.b = vf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean I2;
        switch (this.a) {
            case 0:
                of2 of2Var = this.b.rb;
                if (of2Var != null) {
                    of2Var.r();
                    break;
                }
                break;
            default:
                vf2 vf2Var = this.b;
                if2 if2Var = vf2Var.Vb;
                hh7 hh7Var = vf2Var.W5;
                if (hh7Var != null && (I2 = vf2Var.I2(hh7Var)) != vf2Var.n3) {
                    vf2Var.n3 = I2;
                    if (I2) {
                        hh7 hh7Var2 = vf2Var.W5;
                        vf2Var.W5 = null;
                        vf2Var.M3(hh7Var2, vf2Var.N, vf2Var.I, vf2Var.H, vf2Var.J);
                    } else {
                        an.i3(if2Var, 1000L);
                        vf2Var.Eb = true;
                        int M = vf2Var.j7 - an.M(91.0f);
                        vf2Var.k3 = new StaticLayout(TextUtils.ellipsize(oo6.M0(2131753919, null), fqd.B2, M, TextUtils.TruncateAt.END), fqd.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!vf2Var.n3) {
                    RectF rectF = vf2Var.i4;
                    vf2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (vf2Var.Eb) {
                        an.i3(if2Var, 1000L);
                        break;
                    }
                } else {
                    vf2Var.invalidate();
                    vf2Var.Eb = false;
                    break;
                }
                break;
        }
    }
}
