// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sz6 extends k17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq b;

    public /* synthetic */ sz6(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override // k17
    public final void d(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).f();
                break;
            case 2:
                ((s07) cqVar).e();
                break;
            case 3:
                ((d17) cqVar).n();
                break;
        }
    }

    @Override // k17
    public final void e(p17 p17Var) {
        w64 b;
        f17 f17Var;
        byte b2 = this.a;
        cq cqVar = this.b;
        switch (b2) {
            case 0:
                ((vz6) cqVar).f();
                break;
            case 1:
                ((i07) cqVar).q(true);
                break;
            case 2:
                ((s07) cqVar).e();
                break;
            default:
                d17 d17Var = (d17) cqVar;
                if (p17Var == d17Var.r && p17.a() != null) {
                    o17 o17Var = p17Var.a;
                    r17.b();
                    for (p17 p17Var2 : DesugarCollections.unmodifiableList(o17Var.b)) {
                        if (!DesugarCollections.unmodifiableList(d17Var.r.v).contains(p17Var2) && (b = d17Var.r.b(p17Var2)) != null && (f17Var = (f17) b.b) != null && f17Var.d && !d17Var.w.contains(p17Var2)) {
                            d17Var.o();
                            d17Var.l();
                            break;
                        }
                    }
                }
                d17Var.n();
                break;
        }
    }

    @Override // k17
    public final void f(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).f();
                break;
            case 2:
                ((s07) cqVar).e();
                break;
            case 3:
                ((d17) cqVar).n();
                break;
        }
    }

    @Override // k17
    public final void g(p17 p17Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((vz6) cqVar).dismiss();
                break;
            case 2:
                ((s07) cqVar).dismiss();
                break;
            case 3:
                d17 d17Var = (d17) cqVar;
                d17Var.r = p17Var;
                d17Var.o();
                d17Var.l();
                break;
        }
    }

    @Override // k17
    public final void i() {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                ((i07) cqVar).q(false);
                break;
            case 3:
                ((d17) cqVar).n();
                break;
        }
    }

    @Override // k17
    public final void k(p17 p17Var) {
        v07 v07Var;
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                i07 i07Var = (i07) cqVar;
                SeekBar seekBar = (SeekBar) i07Var.i0.get(p17Var);
                int i = p17Var.p;
                short s = i07.G0;
                if (seekBar != null && i07Var.d0 != p17Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = d17.k0;
                d17 d17Var = (d17) cqVar;
                if (d17Var.N != p17Var && (v07Var = (v07) d17Var.M.get(p17Var.c)) != null) {
                    int i3 = v07Var.v.p;
                    v07Var.u(i3 == 0);
                    v07Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
