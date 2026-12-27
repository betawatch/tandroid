// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p77 extends g97 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr b;

    public /* synthetic */ p77(cr crVar, byte b) {
        this.a = b;
        this.b = crVar;
    }

    @Override // g97
    public final void d(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).f();
                break;
            case 2:
                ((o87) crVar).e();
                break;
            case 3:
                ((z87) crVar).n();
                break;
        }
    }

    @Override // g97
    public final void e(l97 l97Var) {
        bl3 b;
        b97 b97Var;
        byte b2 = this.a;
        cr crVar = this.b;
        switch (b2) {
            case 0:
                ((s77) crVar).f();
                break;
            case 1:
                ((e87) crVar).q(true);
                break;
            case 2:
                ((o87) crVar).e();
                break;
            default:
                z87 z87Var = (z87) crVar;
                if (l97Var == z87Var.r && l97.a() != null) {
                    k97 k97Var = l97Var.a;
                    n97.b();
                    for (l97 l97Var2 : DesugarCollections.unmodifiableList(k97Var.b)) {
                        if (!DesugarCollections.unmodifiableList(z87Var.r.v).contains(l97Var2) && (b = z87Var.r.b(l97Var2)) != null && (b97Var = (b97) b.b) != null && b97Var.d && !z87Var.w.contains(l97Var2)) {
                            z87Var.o();
                            z87Var.l();
                            break;
                        }
                    }
                }
                z87Var.n();
                break;
        }
    }

    @Override // g97
    public final void f(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).f();
                break;
            case 2:
                ((o87) crVar).e();
                break;
            case 3:
                ((z87) crVar).n();
                break;
        }
    }

    @Override // g97
    public final void g(l97 l97Var) {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 0:
                ((s77) crVar).dismiss();
                break;
            case 2:
                ((o87) crVar).dismiss();
                break;
            case 3:
                z87 z87Var = (z87) crVar;
                z87Var.r = l97Var;
                z87Var.o();
                z87Var.l();
                break;
        }
    }

    @Override // g97
    public final void i() {
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                ((e87) crVar).q(false);
                break;
            case 3:
                ((z87) crVar).n();
                break;
        }
    }

    @Override // g97
    public final void k(l97 l97Var) {
        r87 r87Var;
        byte b = this.a;
        cr crVar = this.b;
        switch (b) {
            case 1:
                e87 e87Var = (e87) crVar;
                SeekBar seekBar = (SeekBar) e87Var.l0.get(l97Var);
                int i = l97Var.p;
                short s = e87.J0;
                if (seekBar != null && e87Var.g0 != l97Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = z87.n0;
                z87 z87Var = (z87) crVar;
                if (z87Var.Q != l97Var && (r87Var = (r87) z87Var.P.get(l97Var.c)) != null) {
                    int i3 = r87Var.v.p;
                    r87Var.u(i3 == 0);
                    r87Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
