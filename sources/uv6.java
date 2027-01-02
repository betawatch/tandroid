// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uv6 extends lx6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq b;

    public /* synthetic */ uv6(rq rqVar, byte b) {
        this.a = b;
        this.b = rqVar;
    }

    @Override // lx6
    public final void d(qx6 qx6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((xv6) rqVar).f();
                break;
            case 2:
                ((sw6) rqVar).e();
                break;
            case 3:
                ((dx6) rqVar).n();
                break;
        }
    }

    @Override // lx6
    public final void e(qx6 qx6Var) {
        ya3 b;
        fx6 fx6Var;
        byte b2 = this.a;
        rq rqVar = this.b;
        switch (b2) {
            case 0:
                ((xv6) rqVar).f();
                break;
            case 1:
                ((iw6) rqVar).q(true);
                break;
            case 2:
                ((sw6) rqVar).e();
                break;
            default:
                dx6 dx6Var = (dx6) rqVar;
                if (qx6Var == dx6Var.r && qx6.a() != null) {
                    px6 px6Var = qx6Var.a;
                    sx6.b();
                    for (qx6 qx6Var2 : DesugarCollections.unmodifiableList(px6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(dx6Var.r.v).contains(qx6Var2) && (b = dx6Var.r.b(qx6Var2)) != null && (fx6Var = (fx6) b.b) != null && fx6Var.d && !dx6Var.w.contains(qx6Var2)) {
                            dx6Var.o();
                            dx6Var.l();
                            break;
                        }
                    }
                }
                dx6Var.n();
                break;
        }
    }

    @Override // lx6
    public final void f(qx6 qx6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((xv6) rqVar).f();
                break;
            case 2:
                ((sw6) rqVar).e();
                break;
            case 3:
                ((dx6) rqVar).n();
                break;
        }
    }

    @Override // lx6
    public final void g(qx6 qx6Var) {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 0:
                ((xv6) rqVar).dismiss();
                break;
            case 2:
                ((sw6) rqVar).dismiss();
                break;
            case 3:
                dx6 dx6Var = (dx6) rqVar;
                dx6Var.r = qx6Var;
                dx6Var.o();
                dx6Var.l();
                break;
        }
    }

    @Override // lx6
    public final void i() {
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                ((iw6) rqVar).q(false);
                break;
            case 3:
                ((dx6) rqVar).n();
                break;
        }
    }

    @Override // lx6
    public final void k(qx6 qx6Var) {
        vw6 vw6Var;
        byte b = this.a;
        rq rqVar = this.b;
        switch (b) {
            case 1:
                iw6 iw6Var = (iw6) rqVar;
                SeekBar seekBar = (SeekBar) iw6Var.l0.get(qx6Var);
                int i = qx6Var.p;
                short s = iw6.J0;
                if (seekBar != null && iw6Var.g0 != qx6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = dx6.n0;
                dx6 dx6Var = (dx6) rqVar;
                if (dx6Var.Q != qx6Var && (vw6Var = (vw6) dx6Var.P.get(qx6Var.c)) != null) {
                    int i3 = vw6Var.v.p;
                    vw6Var.u(i3 == 0);
                    vw6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
