// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;

    public /* synthetic */ tb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                yb2 yb2Var = this.b.fb;
                if (yb2Var != null) {
                    yb2Var.r();
                    break;
                }
                break;
            default:
                ec2 ec2Var = this.b;
                tb2 tb2Var = ec2Var.Jb;
                y57 y57Var = ec2Var.Q5;
                if (y57Var != null && (z2 = ec2Var.z2(y57Var)) != ec2Var.h3) {
                    ec2Var.h3 = z2;
                    if (z2) {
                        y57 y57Var2 = ec2Var.Q5;
                        ec2Var.Q5 = null;
                        ec2Var.z3(y57Var2, ec2Var.L, ec2Var.G, ec2Var.F, ec2Var.H, false);
                    } else {
                        gl.e3(tb2Var, 1000L);
                        ec2Var.sb = true;
                        int M = ec2Var.b7 - gl.M(91.0f);
                        ec2Var.e3 = new StaticLayout(TextUtils.ellipsize(sc6.M0(2131753951, null), pqb.H2, M, TextUtils.TruncateAt.END), pqb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!ec2Var.h3) {
                    RectF rectF = ec2Var.c4;
                    ec2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (ec2Var.sb) {
                        gl.e3(tb2Var, 1000L);
                        break;
                    }
                } else {
                    ec2Var.invalidate();
                    ec2Var.sb = false;
                    break;
                }
                break;
        }
    }
}
