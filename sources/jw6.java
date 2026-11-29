// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jw6 extends by6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq b;

    public /* synthetic */ jw6(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override // by6
    public final void d(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).f();
                break;
            case 2:
                ((jx6) dqVar).e();
                break;
            case 3:
                ((ux6) dqVar).n();
                break;
        }
    }

    @Override // by6
    public final void e(gy6 gy6Var) {
        ci4 b;
        wx6 wx6Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((mw6) dqVar).f();
                break;
            case 1:
                ((zw6) dqVar).q(true);
                break;
            case 2:
                ((jx6) dqVar).e();
                break;
            default:
                ux6 ux6Var = (ux6) dqVar;
                if (gy6Var == ux6Var.r && gy6.a() != null) {
                    fy6 fy6Var = gy6Var.a;
                    iy6.b();
                    for (gy6 gy6Var2 : DesugarCollections.unmodifiableList(fy6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(ux6Var.r.v).contains(gy6Var2) && (b = ux6Var.r.b(gy6Var2)) != null && (wx6Var = (wx6) b.b) != null && wx6Var.d && !ux6Var.w.contains(gy6Var2)) {
                            ux6Var.o();
                            ux6Var.l();
                            break;
                        }
                    }
                }
                ux6Var.n();
                break;
        }
    }

    @Override // by6
    public final void f(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).f();
                break;
            case 2:
                ((jx6) dqVar).e();
                break;
            case 3:
                ((ux6) dqVar).n();
                break;
        }
    }

    @Override // by6
    public final void g(gy6 gy6Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((mw6) dqVar).dismiss();
                break;
            case 2:
                ((jx6) dqVar).dismiss();
                break;
            case 3:
                ux6 ux6Var = (ux6) dqVar;
                ux6Var.r = gy6Var;
                ux6Var.o();
                ux6Var.l();
                break;
        }
    }

    @Override // by6
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((zw6) dqVar).q(false);
                break;
            case 3:
                ((ux6) dqVar).n();
                break;
        }
    }

    @Override // by6
    public final void k(gy6 gy6Var) {
        mx6 mx6Var;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                zw6 zw6Var = (zw6) dqVar;
                SeekBar seekBar = (SeekBar) zw6Var.i0.get(gy6Var);
                int i = gy6Var.p;
                short s = zw6.G0;
                if (seekBar != null && zw6Var.d0 != gy6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = ux6.k0;
                ux6 ux6Var = (ux6) dqVar;
                if (ux6Var.N != gy6Var && (mx6Var = (mx6) ux6Var.M.get(gy6Var.c)) != null) {
                    int i3 = mx6Var.v.p;
                    mx6Var.u(i3 == 0);
                    mx6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
