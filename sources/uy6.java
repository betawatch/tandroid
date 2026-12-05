// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uy6 extends m07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qp b;

    public /* synthetic */ uy6(qp qpVar, byte b) {
        this.a = b;
        this.b = qpVar;
    }

    @Override // m07
    public final void d(r07 r07Var) {
        byte b = this.a;
        qp qpVar = this.b;
        switch (b) {
            case 0:
                ((xy6) qpVar).f();
                break;
            case 2:
                ((tz6) qpVar).e();
                break;
            case 3:
                ((e07) qpVar).n();
                break;
        }
    }

    @Override // m07
    public final void e(r07 r07Var) {
        or3 b;
        g07 g07Var;
        byte b2 = this.a;
        qp qpVar = this.b;
        switch (b2) {
            case 0:
                ((xy6) qpVar).f();
                break;
            case 1:
                ((jz6) qpVar).q(true);
                break;
            case 2:
                ((tz6) qpVar).e();
                break;
            default:
                e07 e07Var = (e07) qpVar;
                if (r07Var == e07Var.r && r07.a() != null) {
                    q07 q07Var = r07Var.a;
                    t07.b();
                    for (r07 r07Var2 : DesugarCollections.unmodifiableList(q07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(e07Var.r.v).contains(r07Var2) && (b = e07Var.r.b(r07Var2)) != null && (g07Var = (g07) b.a) != null && g07Var.d && !e07Var.w.contains(r07Var2)) {
                            e07Var.o();
                            e07Var.l();
                            break;
                        }
                    }
                }
                e07Var.n();
                break;
        }
    }

    @Override // m07
    public final void f(r07 r07Var) {
        byte b = this.a;
        qp qpVar = this.b;
        switch (b) {
            case 0:
                ((xy6) qpVar).f();
                break;
            case 2:
                ((tz6) qpVar).e();
                break;
            case 3:
                ((e07) qpVar).n();
                break;
        }
    }

    @Override // m07
    public final void g(r07 r07Var) {
        byte b = this.a;
        qp qpVar = this.b;
        switch (b) {
            case 0:
                ((xy6) qpVar).dismiss();
                break;
            case 2:
                ((tz6) qpVar).dismiss();
                break;
            case 3:
                e07 e07Var = (e07) qpVar;
                e07Var.r = r07Var;
                e07Var.o();
                e07Var.l();
                break;
        }
    }

    @Override // m07
    public final void i() {
        byte b = this.a;
        qp qpVar = this.b;
        switch (b) {
            case 1:
                ((jz6) qpVar).q(false);
                break;
            case 3:
                ((e07) qpVar).n();
                break;
        }
    }

    @Override // m07
    public final void k(r07 r07Var) {
        wz6 wz6Var;
        byte b = this.a;
        qp qpVar = this.b;
        switch (b) {
            case 1:
                jz6 jz6Var = (jz6) qpVar;
                SeekBar seekBar = (SeekBar) jz6Var.i0.get(r07Var);
                int i = r07Var.p;
                short s = jz6.G0;
                if (seekBar != null && jz6Var.d0 != r07Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = e07.k0;
                e07 e07Var = (e07) qpVar;
                if (e07Var.N != r07Var && (wz6Var = (wz6) e07Var.M.get(r07Var.c)) != null) {
                    int i3 = wz6Var.v.p;
                    wz6Var.u(i3 == 0);
                    wz6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
