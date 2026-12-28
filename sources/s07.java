// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s07 extends j27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq b;

    public /* synthetic */ s07(pq pqVar, byte b) {
        this.a = b;
        this.b = pqVar;
    }

    @Override // j27
    public final void d(o27 o27Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((v07) pqVar).f();
                break;
            case 2:
                ((q17) pqVar).e();
                break;
            case 3:
                ((b27) pqVar).n();
                break;
        }
    }

    @Override // j27
    public final void e(o27 o27Var) {
        mk4 b;
        d27 d27Var;
        byte b2 = this.a;
        pq pqVar = this.b;
        switch (b2) {
            case 0:
                ((v07) pqVar).f();
                break;
            case 1:
                ((g17) pqVar).q(true);
                break;
            case 2:
                ((q17) pqVar).e();
                break;
            default:
                b27 b27Var = (b27) pqVar;
                if (o27Var == b27Var.r && o27.a() != null) {
                    n27 n27Var = o27Var.a;
                    q27.b();
                    for (o27 o27Var2 : DesugarCollections.unmodifiableList(n27Var.b)) {
                        if (!DesugarCollections.unmodifiableList(b27Var.r.v).contains(o27Var2) && (b = b27Var.r.b(o27Var2)) != null && (d27Var = (d27) b.a) != null && d27Var.d && !b27Var.w.contains(o27Var2)) {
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

    @Override // j27
    public final void f(o27 o27Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((v07) pqVar).f();
                break;
            case 2:
                ((q17) pqVar).e();
                break;
            case 3:
                ((b27) pqVar).n();
                break;
        }
    }

    @Override // j27
    public final void g(o27 o27Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((v07) pqVar).dismiss();
                break;
            case 2:
                ((q17) pqVar).dismiss();
                break;
            case 3:
                b27 b27Var = (b27) pqVar;
                b27Var.r = o27Var;
                b27Var.o();
                b27Var.l();
                break;
        }
    }

    @Override // j27
    public final void i() {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 1:
                ((g17) pqVar).q(false);
                break;
            case 3:
                ((b27) pqVar).n();
                break;
        }
    }

    @Override // j27
    public final void k(o27 o27Var) {
        t17 t17Var;
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 1:
                g17 g17Var = (g17) pqVar;
                SeekBar seekBar = (SeekBar) g17Var.l0.get(o27Var);
                int i = o27Var.p;
                short s = g17.J0;
                if (seekBar != null && g17Var.g0 != o27Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = b27.n0;
                b27 b27Var = (b27) pqVar;
                if (b27Var.Q != o27Var && (t17Var = (t17) b27Var.P.get(o27Var.c)) != null) {
                    int i3 = t17Var.v.p;
                    t17Var.u(i3 == 0);
                    t17Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
