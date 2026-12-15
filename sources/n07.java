// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n07 extends e27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq b;

    public /* synthetic */ n07(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override // e27
    public final void d(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).f();
                break;
            case 2:
                ((m17) dqVar).e();
                break;
            case 3:
                ((x17) dqVar).n();
                break;
        }
    }

    @Override // e27
    public final void e(j27 j27Var) {
        pd3 b;
        z17 z17Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((q07) dqVar).f();
                break;
            case 1:
                ((c17) dqVar).q(true);
                break;
            case 2:
                ((m17) dqVar).e();
                break;
            default:
                x17 x17Var = (x17) dqVar;
                if (j27Var == x17Var.r && j27.a() != null) {
                    i27 i27Var = j27Var.a;
                    l27.b();
                    for (j27 j27Var2 : DesugarCollections.unmodifiableList(i27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(x17Var.r.v).contains(j27Var2) && (b = x17Var.r.b(j27Var2)) != null && (z17Var = (z17) b.b) != null && z17Var.d && !x17Var.w.contains(j27Var2)) {
                            x17Var.o();
                            x17Var.l();
                            break;
                        }
                    }
                }
                x17Var.n();
                break;
        }
    }

    @Override // e27
    public final void f(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).f();
                break;
            case 2:
                ((m17) dqVar).e();
                break;
            case 3:
                ((x17) dqVar).n();
                break;
        }
    }

    @Override // e27
    public final void g(j27 j27Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((q07) dqVar).dismiss();
                break;
            case 2:
                ((m17) dqVar).dismiss();
                break;
            case 3:
                x17 x17Var = (x17) dqVar;
                x17Var.r = j27Var;
                x17Var.o();
                x17Var.l();
                break;
        }
    }

    @Override // e27
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((c17) dqVar).q(false);
                break;
            case 3:
                ((x17) dqVar).n();
                break;
        }
    }

    @Override // e27
    public final void k(j27 j27Var) {
        p17 p17Var;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                c17 c17Var = (c17) dqVar;
                SeekBar seekBar = (SeekBar) c17Var.i0.get(j27Var);
                int i = j27Var.p;
                short s = c17.G0;
                if (seekBar != null && c17Var.d0 != j27Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = x17.k0;
                x17 x17Var = (x17) dqVar;
                if (x17Var.N != j27Var && (p17Var = (p17) x17Var.M.get(j27Var.c)) != null) {
                    int i3 = p17Var.v.p;
                    p17Var.u(i3 == 0);
                    p17Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
