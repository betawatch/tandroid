// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b77 extends s87 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr b;

    public /* synthetic */ b77(cr crVar, byte b) {
        this.a = b;
        this.b = crVar;
    }

    @Override // s87
    public final void d(x87 x87Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((e77) crVar).f();
                break;
            case 2:
                ((a87) crVar).e();
                break;
            case 3:
                ((l87) crVar).n();
                break;
        }
    }

    @Override // s87
    public final void e(x87 x87Var) {
        al3 b;
        n87 n87Var;
        byte b2 = this.a;
        cr crVar = this.b;
        switch (b2) {
            case 0:
                ((e77) crVar).f();
                break;
            case 1:
                ((q77) crVar).q(true);
                break;
            case 2:
                ((a87) crVar).e();
                break;
            default:
                l87 l87Var = (l87) crVar;
                if (x87Var == l87Var.r && x87.a() != null) {
                    w87 w87Var = x87Var.a;
                    z87.b();
                    for (x87 x87Var2 : DesugarCollections.unmodifiableList(w87Var.b)) {
                        if (!DesugarCollections.unmodifiableList(l87Var.r.v).contains(x87Var2) && (b = l87Var.r.b(x87Var2)) != null && (n87Var = (n87) b.b) != null && n87Var.d && !l87Var.w.contains(x87Var2)) {
                            l87Var.o();
                            l87Var.l();
                            break;
                        }
                    }
                }
                l87Var.n();
                break;
        }
    }

    @Override // s87
    public final void f(x87 x87Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((e77) crVar).f();
                break;
            case 2:
                ((a87) crVar).e();
                break;
            case 3:
                ((l87) crVar).n();
                break;
        }
    }

    @Override // s87
    public final void g(x87 x87Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((e77) crVar).dismiss();
                break;
            case 2:
                ((a87) crVar).dismiss();
                break;
            case 3:
                l87 l87Var = (l87) crVar;
                l87Var.r = x87Var;
                l87Var.o();
                l87Var.l();
                break;
        }
    }

    @Override // s87
    public final void i() {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                ((q77) crVar).q(false);
                break;
            case 3:
                ((l87) crVar).n();
                break;
        }
    }

    @Override // s87
    public final void k(x87 x87Var) {
        d87 d87Var;
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                q77 q77Var = (q77) crVar;
                SeekBar seekBar = (SeekBar) q77Var.l0.get(x87Var);
                int i = x87Var.p;
                short s = q77.J0;
                if (seekBar != null && q77Var.g0 != x87Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = l87.n0;
                l87 l87Var = (l87) crVar;
                if (l87Var.Q != x87Var && (d87Var = (d87) l87Var.P.get(x87Var.c)) != null) {
                    int i3 = d87Var.v.p;
                    d87Var.u(i3 == 0);
                    d87Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
