// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class px6 extends hz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp b;

    public /* synthetic */ px6(cp cpVar, byte b) {
        this.a = b;
        this.b = cpVar;
    }

    @Override // hz6
    public final void d(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).f();
                break;
            case 2:
                ((oy6) cpVar).e();
                break;
            case 3:
                ((zy6) cpVar).n();
                break;
        }
    }

    @Override // hz6
    public final void e(mz6 mz6Var) {
        sq3 b;
        bz6 bz6Var;
        byte b2 = this.a;
        cp cpVar = this.b;
        switch (b2) {
            case 0:
                ((sx6) cpVar).f();
                break;
            case 1:
                ((ey6) cpVar).q(true);
                break;
            case 2:
                ((oy6) cpVar).e();
                break;
            default:
                zy6 zy6Var = (zy6) cpVar;
                if (mz6Var == zy6Var.r && mz6.a() != null) {
                    lz6 lz6Var = mz6Var.a;
                    oz6.b();
                    for (mz6 mz6Var2 : DesugarCollections.unmodifiableList(lz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(zy6Var.r.v).contains(mz6Var2) && (b = zy6Var.r.b(mz6Var2)) != null && (bz6Var = (bz6) b.a) != null && bz6Var.d && !zy6Var.w.contains(mz6Var2)) {
                            zy6Var.o();
                            zy6Var.l();
                            break;
                        }
                    }
                }
                zy6Var.n();
                break;
        }
    }

    @Override // hz6
    public final void f(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).f();
                break;
            case 2:
                ((oy6) cpVar).e();
                break;
            case 3:
                ((zy6) cpVar).n();
                break;
        }
    }

    @Override // hz6
    public final void g(mz6 mz6Var) {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 0:
                ((sx6) cpVar).dismiss();
                break;
            case 2:
                ((oy6) cpVar).dismiss();
                break;
            case 3:
                zy6 zy6Var = (zy6) cpVar;
                zy6Var.r = mz6Var;
                zy6Var.o();
                zy6Var.l();
                break;
        }
    }

    @Override // hz6
    public final void i() {
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ((ey6) cpVar).q(false);
                break;
            case 3:
                ((zy6) cpVar).n();
                break;
        }
    }

    @Override // hz6
    public final void k(mz6 mz6Var) {
        ry6 ry6Var;
        byte b = this.a;
        cp cpVar = this.b;
        switch (b) {
            case 1:
                ey6 ey6Var = (ey6) cpVar;
                SeekBar seekBar = (SeekBar) ey6Var.i0.get(mz6Var);
                int i = mz6Var.p;
                short s = ey6.G0;
                if (seekBar != null && ey6Var.d0 != mz6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = zy6.k0;
                zy6 zy6Var = (zy6) cpVar;
                if (zy6Var.N != mz6Var && (ry6Var = (ry6) zy6Var.M.get(mz6Var.c)) != null) {
                    int i3 = ry6Var.v.p;
                    ry6Var.u(i3 == 0);
                    ry6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
