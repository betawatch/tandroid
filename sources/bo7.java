// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo7 b;

    public /* synthetic */ bo7(qo7 qo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        r3 = null;
        fl6 fl6Var = null;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.R = null;
                qo7Var.w0(2, true);
                break;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                r4d r4dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((r4dVar == null || r4dVar.c <= 0) && qo7Var.O != (i = qo7Var.P)) {
                    qo7Var.O = i;
                    qo7Var.K0(false);
                    break;
                }
                break;
            case 2:
                qb4 qb4Var = qo7Var.a0;
                gb4[] gb4VarArr = qo7Var.Y;
                if (qo7Var.getParentLayout() != null) {
                    for (e eVar : qo7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof fl6) {
                            fl6Var = (fl6) eVar;
                        }
                    }
                }
                boolean z = fl6Var != null && fl6Var.c0() == qo7Var;
                boolean z2 = hb4.e(fl6Var) && !hb4.b(qo7Var);
                boolean z3 = z && z2;
                qb4Var.c(z2, z3, PhotoViewer.C0() && PhotoViewer.r0().V0(), hb4.l(qo7Var));
                if (!z && qo7Var.c0) {
                    qb4Var.b();
                }
                qo7Var.c0 = z;
                boolean z4 = false;
                for (int i2 = 0; i2 < gb4VarArr.length; i2++) {
                    boolean z5 = z2 && hb4.d(qo7Var.b[i2].f);
                    z4 |= z5;
                    qo7Var.M0(i2);
                    gb4VarArr[i2].a.b(z5);
                    gb4VarArr[i2].a.c();
                }
                hm.d3(qo7Var.Z, (z4 || z3) ? 100L : 400L);
                break;
            case 3:
                qo7Var.H.setVisibility(8);
                break;
            default:
                qo7Var.j0();
                break;
        }
    }
}
