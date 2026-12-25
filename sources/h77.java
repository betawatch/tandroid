// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h77 extends z87 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er b;

    public /* synthetic */ h77(er erVar, byte b) {
        this.a = b;
        this.b = erVar;
    }

    @Override // z87
    public final void d(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).f();
                break;
            case 2:
                ((g87) erVar).e();
                break;
            case 3:
                ((r87) erVar).n();
                break;
        }
    }

    @Override // z87
    public final void e(e97 e97Var) {
        ci3 b;
        t87 t87Var;
        byte b2 = this.a;
        er erVar = this.b;
        switch (b2) {
            case 0:
                ((k77) erVar).f();
                break;
            case 1:
                ((w77) erVar).q(true);
                break;
            case 2:
                ((g87) erVar).e();
                break;
            default:
                r87 r87Var = (r87) erVar;
                if (e97Var == r87Var.r && e97.a() != null) {
                    d97 d97Var = e97Var.a;
                    g97.b();
                    for (e97 e97Var2 : DesugarCollections.unmodifiableList(d97Var.b)) {
                        if (!DesugarCollections.unmodifiableList(r87Var.r.v).contains(e97Var2) && (b = r87Var.r.b(e97Var2)) != null && (t87Var = (t87) b.a) != null && t87Var.d && !r87Var.w.contains(e97Var2)) {
                            r87Var.o();
                            r87Var.l();
                            break;
                        }
                    }
                }
                r87Var.n();
                break;
        }
    }

    @Override // z87
    public final void f(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).f();
                break;
            case 2:
                ((g87) erVar).e();
                break;
            case 3:
                ((r87) erVar).n();
                break;
        }
    }

    @Override // z87
    public final void g(e97 e97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((k77) erVar).dismiss();
                break;
            case 2:
                ((g87) erVar).dismiss();
                break;
            case 3:
                r87 r87Var = (r87) erVar;
                r87Var.r = e97Var;
                r87Var.o();
                r87Var.l();
                break;
        }
    }

    @Override // z87
    public final void i() {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                ((w77) erVar).q(false);
                break;
            case 3:
                ((r87) erVar).n();
                break;
        }
    }

    @Override // z87
    public final void k(e97 e97Var) {
        j87 j87Var;
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                w77 w77Var = (w77) erVar;
                SeekBar seekBar = (SeekBar) w77Var.l0.get(e97Var);
                int i = e97Var.p;
                short s = w77.J0;
                if (seekBar != null && w77Var.g0 != e97Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = r87.n0;
                r87 r87Var = (r87) erVar;
                if (r87Var.Q != e97Var && (j87Var = (j87) r87Var.P.get(e97Var.c)) != null) {
                    int i3 = j87Var.v.p;
                    j87Var.u(i3 == 0);
                    j87Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
