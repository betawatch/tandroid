// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hy6 extends a07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp b;

    public /* synthetic */ hy6(pp ppVar, byte b) {
        this.a = b;
        this.b = ppVar;
    }

    @Override // a07
    public final void d(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).f();
                break;
            case 2:
                ((hz6) ppVar).e();
                break;
            case 3:
                ((sz6) ppVar).n();
                break;
        }
    }

    @Override // a07
    public final void e(f07 f07Var) {
        nz3 b;
        uz6 uz6Var;
        byte b2 = this.a;
        pp ppVar = this.b;
        switch (b2) {
            case 0:
                ((ky6) ppVar).f();
                break;
            case 1:
                ((xy6) ppVar).q(true);
                break;
            case 2:
                ((hz6) ppVar).e();
                break;
            default:
                sz6 sz6Var = (sz6) ppVar;
                if (f07Var == sz6Var.r && f07.a() != null) {
                    e07 e07Var = f07Var.a;
                    h07.b();
                    for (f07 f07Var2 : DesugarCollections.unmodifiableList(e07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(sz6Var.r.v).contains(f07Var2) && (b = sz6Var.r.b(f07Var2)) != null && (uz6Var = (uz6) b.b) != null && uz6Var.d && !sz6Var.w.contains(f07Var2)) {
                            sz6Var.o();
                            sz6Var.l();
                            break;
                        }
                    }
                }
                sz6Var.n();
                break;
        }
    }

    @Override // a07
    public final void f(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).f();
                break;
            case 2:
                ((hz6) ppVar).e();
                break;
            case 3:
                ((sz6) ppVar).n();
                break;
        }
    }

    @Override // a07
    public final void g(f07 f07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ky6) ppVar).dismiss();
                break;
            case 2:
                ((hz6) ppVar).dismiss();
                break;
            case 3:
                sz6 sz6Var = (sz6) ppVar;
                sz6Var.r = f07Var;
                sz6Var.o();
                sz6Var.l();
                break;
        }
    }

    @Override // a07
    public final void i() {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                ((xy6) ppVar).q(false);
                break;
            case 3:
                ((sz6) ppVar).n();
                break;
        }
    }

    @Override // a07
    public final void k(f07 f07Var) {
        kz6 kz6Var;
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                xy6 xy6Var = (xy6) ppVar;
                SeekBar seekBar = (SeekBar) xy6Var.i0.get(f07Var);
                int i = f07Var.p;
                short s = xy6.G0;
                if (seekBar != null && xy6Var.d0 != f07Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = sz6.k0;
                sz6 sz6Var = (sz6) ppVar;
                if (sz6Var.N != f07Var && (kz6Var = (kz6) sz6Var.M.get(f07Var.c)) != null) {
                    int i3 = kz6Var.v.p;
                    kz6Var.u(i3 == 0);
                    kz6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
