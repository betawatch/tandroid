// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cy6 extends sz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq b;

    public /* synthetic */ cy6(rq rqVar, byte b) {
        this.a = b;
        this.b = rqVar;
    }

    @Override // sz6
    public final void d(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).f();
                break;
            case 2:
                ((az6) rqVar).e();
                break;
            case 3:
                ((lz6) rqVar).n();
                break;
        }
    }

    @Override // sz6
    public final void e(xz6 xz6Var) {
        ej4 b;
        nz6 nz6Var;
        byte b2 = this.a;
        rq rqVar = this.b;
        switch (b2) {
            case 0:
                ((fy6) rqVar).f();
                break;
            case 1:
                ((qy6) rqVar).q(true);
                break;
            case 2:
                ((az6) rqVar).e();
                break;
            default:
                lz6 lz6Var = (lz6) rqVar;
                if (xz6Var == lz6Var.r && xz6.a() != null) {
                    wz6 wz6Var = xz6Var.a;
                    zz6.b();
                    for (xz6 xz6Var2 : DesugarCollections.unmodifiableList(wz6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(lz6Var.r.v).contains(xz6Var2) && (b = lz6Var.r.b(xz6Var2)) != null && (nz6Var = (nz6) b.b) != null && nz6Var.d && !lz6Var.w.contains(xz6Var2)) {
                            lz6Var.o();
                            lz6Var.l();
                            break;
                        }
                    }
                }
                lz6Var.n();
                break;
        }
    }

    @Override // sz6
    public final void f(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).f();
                break;
            case 2:
                ((az6) rqVar).e();
                break;
            case 3:
                ((lz6) rqVar).n();
                break;
        }
    }

    @Override // sz6
    public final void g(xz6 xz6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((fy6) rqVar).dismiss();
                break;
            case 2:
                ((az6) rqVar).dismiss();
                break;
            case 3:
                lz6 lz6Var = (lz6) rqVar;
                lz6Var.r = xz6Var;
                lz6Var.o();
                lz6Var.l();
                break;
        }
    }

    @Override // sz6
    public final void i() {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                ((qy6) rqVar).q(false);
                break;
            case 3:
                ((lz6) rqVar).n();
                break;
        }
    }

    @Override // sz6
    public final void k(xz6 xz6Var) {
        dz6 dz6Var;
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                qy6 qy6Var = (qy6) rqVar;
                SeekBar seekBar = (SeekBar) qy6Var.l0.get(xz6Var);
                int i = xz6Var.p;
                short s = qy6.J0;
                if (seekBar != null && qy6Var.g0 != xz6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = lz6.n0;
                lz6 lz6Var = (lz6) rqVar;
                if (lz6Var.Q != xz6Var && (dz6Var = (dz6) lz6Var.P.get(xz6Var.c)) != null) {
                    int i3 = dz6Var.v.p;
                    dz6Var.u(i3 == 0);
                    dz6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
