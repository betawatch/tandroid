// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sw6 extends jy6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp b;

    public /* synthetic */ sw6(dp dpVar, byte b) {
        this.a = b;
        this.b = dpVar;
    }

    @Override // jy6
    public final void d(oy6 oy6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((vw6) dpVar).f();
                break;
            case 2:
                ((rx6) dpVar).e();
                break;
            case 3:
                ((cy6) dpVar).n();
                break;
        }
    }

    @Override // jy6
    public final void e(oy6 oy6Var) {
        zh4 b;
        ey6 ey6Var;
        byte b2 = this.a;
        dp dpVar = this.b;
        switch (b2) {
            case 0:
                ((vw6) dpVar).f();
                break;
            case 1:
                ((hx6) dpVar).q(true);
                break;
            case 2:
                ((rx6) dpVar).e();
                break;
            default:
                cy6 cy6Var = (cy6) dpVar;
                if (oy6Var == cy6Var.r && oy6.a() != null) {
                    ny6 ny6Var = oy6Var.a;
                    qy6.b();
                    for (oy6 oy6Var2 : DesugarCollections.unmodifiableList(ny6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(cy6Var.r.v).contains(oy6Var2) && (b = cy6Var.r.b(oy6Var2)) != null && (ey6Var = (ey6) b.b) != null && ey6Var.d && !cy6Var.w.contains(oy6Var2)) {
                            cy6Var.o();
                            cy6Var.l();
                            break;
                        }
                    }
                }
                cy6Var.n();
                break;
        }
    }

    @Override // jy6
    public final void f(oy6 oy6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((vw6) dpVar).f();
                break;
            case 2:
                ((rx6) dpVar).e();
                break;
            case 3:
                ((cy6) dpVar).n();
                break;
        }
    }

    @Override // jy6
    public final void g(oy6 oy6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((vw6) dpVar).dismiss();
                break;
            case 2:
                ((rx6) dpVar).dismiss();
                break;
            case 3:
                cy6 cy6Var = (cy6) dpVar;
                cy6Var.r = oy6Var;
                cy6Var.o();
                cy6Var.l();
                break;
        }
    }

    @Override // jy6
    public final void i() {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                ((hx6) dpVar).q(false);
                break;
            case 3:
                ((cy6) dpVar).n();
                break;
        }
    }

    @Override // jy6
    public final void k(oy6 oy6Var) {
        ux6 ux6Var;
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                hx6 hx6Var = (hx6) dpVar;
                SeekBar seekBar = (SeekBar) hx6Var.i0.get(oy6Var);
                int i = oy6Var.p;
                short s = hx6.G0;
                if (seekBar != null && hx6Var.d0 != oy6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = cy6.k0;
                cy6 cy6Var = (cy6) dpVar;
                if (cy6Var.N != oy6Var && (ux6Var = (ux6) cy6Var.M.get(oy6Var.c)) != null) {
                    int i3 = ux6Var.v.p;
                    ux6Var.u(i3 == 0);
                    ux6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
