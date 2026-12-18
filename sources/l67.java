// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l67 extends c87 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq b;

    public /* synthetic */ l67(eq eqVar, byte b) {
        this.a = b;
        this.b = eqVar;
    }

    @Override // c87
    public final void d(h87 h87Var) {
        byte b = this.a;
        eq eqVar = this.b;
        switch (b) {
            case 0:
                ((o67) eqVar).f();
                break;
            case 2:
                ((k77) eqVar).e();
                break;
            case 3:
                ((v77) eqVar).n();
                break;
        }
    }

    @Override // c87
    public final void e(h87 h87Var) {
        ah3 b;
        x77 x77Var;
        byte b2 = this.a;
        eq eqVar = this.b;
        switch (b2) {
            case 0:
                ((o67) eqVar).f();
                break;
            case 1:
                ((a77) eqVar).q(true);
                break;
            case 2:
                ((k77) eqVar).e();
                break;
            default:
                v77 v77Var = (v77) eqVar;
                if (h87Var == v77Var.r && h87.a() != null) {
                    g87 g87Var = h87Var.a;
                    j87.b();
                    for (h87 h87Var2 : DesugarCollections.unmodifiableList(g87Var.b)) {
                        if (!DesugarCollections.unmodifiableList(v77Var.r.v).contains(h87Var2) && (b = v77Var.r.b(h87Var2)) != null && (x77Var = (x77) b.a) != null && x77Var.d && !v77Var.w.contains(h87Var2)) {
                            v77Var.o();
                            v77Var.l();
                            break;
                        }
                    }
                }
                v77Var.n();
                break;
        }
    }

    @Override // c87
    public final void f(h87 h87Var) {
        byte b = this.a;
        eq eqVar = this.b;
        switch (b) {
            case 0:
                ((o67) eqVar).f();
                break;
            case 2:
                ((k77) eqVar).e();
                break;
            case 3:
                ((v77) eqVar).n();
                break;
        }
    }

    @Override // c87
    public final void g(h87 h87Var) {
        byte b = this.a;
        eq eqVar = this.b;
        switch (b) {
            case 0:
                ((o67) eqVar).dismiss();
                break;
            case 2:
                ((k77) eqVar).dismiss();
                break;
            case 3:
                v77 v77Var = (v77) eqVar;
                v77Var.r = h87Var;
                v77Var.o();
                v77Var.l();
                break;
        }
    }

    @Override // c87
    public final void i() {
        byte b = this.a;
        eq eqVar = this.b;
        switch (b) {
            case 1:
                ((a77) eqVar).q(false);
                break;
            case 3:
                ((v77) eqVar).n();
                break;
        }
    }

    @Override // c87
    public final void k(h87 h87Var) {
        n77 n77Var;
        byte b = this.a;
        eq eqVar = this.b;
        switch (b) {
            case 1:
                a77 a77Var = (a77) eqVar;
                SeekBar seekBar = (SeekBar) a77Var.l0.get(h87Var);
                int i = h87Var.p;
                short s = a77.J0;
                if (seekBar != null && a77Var.g0 != h87Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = v77.n0;
                v77 v77Var = (v77) eqVar;
                if (v77Var.Q != h87Var && (n77Var = (n77) v77Var.P.get(h87Var.c)) != null) {
                    int i3 = n77Var.v.p;
                    n77Var.u(i3 == 0);
                    n77Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
