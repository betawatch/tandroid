// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t07 extends k27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq b;

    public /* synthetic */ t07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override // k27
    public final void d(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).f();
                break;
            case 2:
                ((s17) dqVar).e();
                break;
            case 3:
                ((d27) dqVar).n();
                break;
        }
    }

    @Override // k27
    public final void e(p27 p27Var) {
        pd3 b;
        f27 f27Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((w07) dqVar).f();
                break;
            case 1:
                ((i17) dqVar).q(true);
                break;
            case 2:
                ((s17) dqVar).e();
                break;
            default:
                d27 d27Var = (d27) dqVar;
                if (p27Var == d27Var.r && p27.a() != null) {
                    o27 o27Var = p27Var.a;
                    r27.b();
                    for (p27 p27Var2 : DesugarCollections.unmodifiableList(o27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(d27Var.r.v).contains(p27Var2) && (b = d27Var.r.b(p27Var2)) != null && (f27Var = (f27) b.b) != null && f27Var.d && !d27Var.w.contains(p27Var2)) {
                            d27Var.o();
                            d27Var.l();
                            break;
                        }
                    }
                }
                d27Var.n();
                break;
        }
    }

    @Override // k27
    public final void f(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).f();
                break;
            case 2:
                ((s17) dqVar).e();
                break;
            case 3:
                ((d27) dqVar).n();
                break;
        }
    }

    @Override // k27
    public final void g(p27 p27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((w07) dqVar).dismiss();
                break;
            case 2:
                ((s17) dqVar).dismiss();
                break;
            case 3:
                d27 d27Var = (d27) dqVar;
                d27Var.r = p27Var;
                d27Var.o();
                d27Var.l();
                break;
        }
    }

    @Override // k27
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((i17) dqVar).q(false);
                break;
            case 3:
                ((d27) dqVar).n();
                break;
        }
    }

    @Override // k27
    public final void k(p27 p27Var) {
        v17 v17Var;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                i17 i17Var = (i17) dqVar;
                SeekBar seekBar = (SeekBar) i17Var.i0.get(p27Var);
                int i = p27Var.p;
                short s = i17.G0;
                if (seekBar != null && i17Var.d0 != p27Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = d27.k0;
                d27 d27Var = (d27) dqVar;
                if (d27Var.N != p27Var && (v17Var = (v17) d27Var.M.get(p27Var.c)) != null) {
                    int i3 = v17Var.v.p;
                    v17Var.u(i3 == 0);
                    v17Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
