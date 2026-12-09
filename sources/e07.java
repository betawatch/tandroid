// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e07 extends w17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq b;

    public /* synthetic */ e07(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override // w17
    public final void d(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).f();
                break;
            case 2:
                ((e17) cqVar).e();
                break;
            case 3:
                ((p17) cqVar).n();
                break;
        }
    }

    @Override // w17
    public final void e(b27 b27Var) {
        tm4 b;
        r17 r17Var;
        byte b2 = this.a;
        cq cqVar = this.b;
        switch (b2) {
            case 0:
                ((h07) cqVar).f();
                break;
            case 1:
                ((u07) cqVar).q(true);
                break;
            case 2:
                ((e17) cqVar).e();
                break;
            default:
                p17 p17Var = (p17) cqVar;
                if (b27Var == p17Var.r && b27.a() != null) {
                    a27 a27Var = b27Var.a;
                    d27.b();
                    for (b27 b27Var2 : DesugarCollections.unmodifiableList(a27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(p17Var.r.v).contains(b27Var2) && (b = p17Var.r.b(b27Var2)) != null && (r17Var = (r17) b.b) != null && r17Var.d && !p17Var.w.contains(b27Var2)) {
                            p17Var.o();
                            p17Var.l();
                            break;
                        }
                    }
                }
                p17Var.n();
                break;
        }
    }

    @Override // w17
    public final void f(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).f();
                break;
            case 2:
                ((e17) cqVar).e();
                break;
            case 3:
                ((p17) cqVar).n();
                break;
        }
    }

    @Override // w17
    public final void g(b27 b27Var) {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 0:
                ((h07) cqVar).dismiss();
                break;
            case 2:
                ((e17) cqVar).dismiss();
                break;
            case 3:
                p17 p17Var = (p17) cqVar;
                p17Var.r = b27Var;
                p17Var.o();
                p17Var.l();
                break;
        }
    }

    @Override // w17
    public final void i() {
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                ((u07) cqVar).q(false);
                break;
            case 3:
                ((p17) cqVar).n();
                break;
        }
    }

    @Override // w17
    public final void k(b27 b27Var) {
        h17 h17Var;
        byte b = this.a;
        cq cqVar = this.b;
        switch (b) {
            case 1:
                u07 u07Var = (u07) cqVar;
                SeekBar seekBar = (SeekBar) u07Var.i0.get(b27Var);
                int i = b27Var.p;
                short s = u07.G0;
                if (seekBar != null && u07Var.d0 != b27Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = p17.k0;
                p17 p17Var = (p17) cqVar;
                if (p17Var.N != b27Var && (h17Var = (h17) p17Var.M.get(b27Var.c)) != null) {
                    int i3 = h17Var.v.p;
                    h17Var.u(i3 == 0);
                    h17Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
