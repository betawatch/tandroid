// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r07 extends i27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq b;

    public /* synthetic */ r07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override // i27
    public final void d(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).f();
                break;
            case 2:
                ((q17) dqVar).e();
                break;
            case 3:
                ((b27) dqVar).n();
                break;
        }
    }

    @Override // i27
    public final void e(n27 n27Var) {
        pd3 b;
        d27 d27Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((u07) dqVar).f();
                break;
            case 1:
                ((g17) dqVar).q(true);
                break;
            case 2:
                ((q17) dqVar).e();
                break;
            default:
                b27 b27Var = (b27) dqVar;
                if (n27Var == b27Var.r && n27.a() != null) {
                    m27 m27Var = n27Var.a;
                    p27.b();
                    for (n27 n27Var2 : DesugarCollections.unmodifiableList(m27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(b27Var.r.v).contains(n27Var2) && (b = b27Var.r.b(n27Var2)) != null && (d27Var = (d27) b.b) != null && d27Var.d && !b27Var.w.contains(n27Var2)) {
                            b27Var.o();
                            b27Var.l();
                            break;
                        }
                    }
                }
                b27Var.n();
                break;
        }
    }

    @Override // i27
    public final void f(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).f();
                break;
            case 2:
                ((q17) dqVar).e();
                break;
            case 3:
                ((b27) dqVar).n();
                break;
        }
    }

    @Override // i27
    public final void g(n27 n27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((u07) dqVar).dismiss();
                break;
            case 2:
                ((q17) dqVar).dismiss();
                break;
            case 3:
                b27 b27Var = (b27) dqVar;
                b27Var.r = n27Var;
                b27Var.o();
                b27Var.l();
                break;
        }
    }

    @Override // i27
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((g17) dqVar).q(false);
                break;
            case 3:
                ((b27) dqVar).n();
                break;
        }
    }

    @Override // i27
    public final void k(n27 n27Var) {
        t17 t17Var;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                g17 g17Var = (g17) dqVar;
                SeekBar seekBar = (SeekBar) g17Var.i0.get(n27Var);
                int i = n27Var.p;
                short s = g17.G0;
                if (seekBar != null && g17Var.d0 != n27Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = b27.k0;
                b27 b27Var = (b27) dqVar;
                if (b27Var.N != n27Var && (t17Var = (t17) b27Var.M.get(n27Var.c)) != null) {
                    int i3 = t17Var.v.p;
                    t17Var.u(i3 == 0);
                    t17Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
