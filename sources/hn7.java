// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;

    public /* synthetic */ hn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        r3 = null;
        kk6 kk6Var = null;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.R = null;
                zn7Var.B0(2, true);
                break;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                g4d g4dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((g4dVar == null || g4dVar.c <= 0) && zn7Var.O != (i = zn7Var.P)) {
                    zn7Var.O = i;
                    zn7Var.Q0(false);
                    break;
                }
                break;
            case 2:
                jb4 jb4Var = zn7Var.a0;
                za4[] za4VarArr = zn7Var.Y;
                if (zn7Var.getParentLayout() != null) {
                    for (e eVar : zn7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof kk6) {
                            kk6Var = (kk6) eVar;
                        }
                    }
                }
                boolean z = kk6Var != null && kk6Var.a0() == zn7Var;
                boolean z2 = ab4.e(kk6Var) && !ab4.b(zn7Var);
                boolean z3 = z && z2;
                jb4Var.c(z2, z3, PhotoViewer.C0() && PhotoViewer.q0().V0(), ab4.l(zn7Var));
                if (!z && zn7Var.c0) {
                    jb4Var.b();
                }
                zn7Var.c0 = z;
                boolean z4 = false;
                for (int i2 = 0; i2 < za4VarArr.length; i2++) {
                    boolean z5 = z2 && ab4.d(zn7Var.b[i2].f);
                    z4 |= z5;
                    zn7Var.S0(i2);
                    za4VarArr[i2].a.b(z5);
                    za4VarArr[i2].a.c();
                }
                gl.e3(zn7Var.Z, (z4 || z3) ? 100L : 400L);
                break;
            case 3:
                zn7Var.H.setVisibility(8);
                break;
            default:
                zn7Var.i0();
                break;
        }
    }
}
