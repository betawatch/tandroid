// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qx6 extends iz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp b;

    public /* synthetic */ qx6(cp cpVar, byte b) {
        this.a = b;
        this.b = cpVar;
    }

    @Override // iz6
    public final void d(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).f();
                break;
            case 2:
                ((py6) cpVar).e();
                break;
            case 3:
                ((az6) cpVar).n();
                break;
        }
    }

    @Override // iz6
    public final void e(nz6 nz6Var) {
        tq3 b;
        cz6 cz6Var;
        byte b2 = this.a;
        cp cpVar = this.b;
        switch (b2) {
            case 0:
                ((tx6) cpVar).f();
                break;
            case 1:
                ((fy6) cpVar).q(true);
                break;
            case 2:
                ((py6) cpVar).e();
                break;
            default:
                az6 az6Var = (az6) cpVar;
                if (nz6Var == az6Var.r && nz6.a() != null) {
                    mz6 mz6Var = nz6Var.a;
                    pz6.b();
                    for (nz6 nz6Var2 : DesugarCollections.unmodifiableList(mz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(az6Var.r.v).contains(nz6Var2) && (b = az6Var.r.b(nz6Var2)) != null && (cz6Var = (cz6) b.a) != null && cz6Var.d && !az6Var.w.contains(nz6Var2)) {
                            az6Var.o();
                            az6Var.l();
                            break;
                        }
                    }
                }
                az6Var.n();
                break;
        }
    }

    @Override // iz6
    public final void f(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).f();
                break;
            case 2:
                ((py6) cpVar).e();
                break;
            case 3:
                ((az6) cpVar).n();
                break;
        }
    }

    @Override // iz6
    public final void g(nz6 nz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((tx6) cpVar).dismiss();
                break;
            case 2:
                ((py6) cpVar).dismiss();
                break;
            case 3:
                az6 az6Var = (az6) cpVar;
                az6Var.r = nz6Var;
                az6Var.o();
                az6Var.l();
                break;
        }
    }

    @Override // iz6
    public final void i() {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ((fy6) cpVar).q(false);
                break;
            case 3:
                ((az6) cpVar).n();
                break;
        }
    }

    @Override // iz6
    public final void k(nz6 nz6Var) {
        sy6 sy6Var;
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                fy6 fy6Var = (fy6) cpVar;
                SeekBar seekBar = (SeekBar) fy6Var.i0.get(nz6Var);
                int i = nz6Var.p;
                short s = fy6.G0;
                if (seekBar != null && fy6Var.d0 != nz6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = az6.k0;
                az6 az6Var = (az6) cpVar;
                if (az6Var.N != nz6Var && (sy6Var = (sy6) az6Var.M.get(nz6Var.c)) != null) {
                    int i3 = sy6Var.v.p;
                    sy6Var.u(i3 == 0);
                    sy6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
