// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pv6 extends ix6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp b;

    public /* synthetic */ pv6(dp dpVar, byte b) {
        this.a = b;
        this.b = dpVar;
    }

    @Override // ix6
    public final void d(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).f();
                break;
            case 2:
                ((pw6) dpVar).e();
                break;
            case 3:
                ((ax6) dpVar).n();
                break;
        }
    }

    @Override // ix6
    public final void e(nx6 nx6Var) {
        e44 b;
        cx6 cx6Var;
        byte b2 = this.a;
        dp dpVar = this.b;
        switch (b2) {
            case 0:
                ((sv6) dpVar).f();
                break;
            case 1:
                ((fw6) dpVar).q(true);
                break;
            case 2:
                ((pw6) dpVar).e();
                break;
            default:
                ax6 ax6Var = (ax6) dpVar;
                if (nx6Var == ax6Var.r && nx6.a() != null) {
                    mx6 mx6Var = nx6Var.a;
                    px6.b();
                    for (nx6 nx6Var2 : DesugarCollections.unmodifiableList(mx6Var.b)) {
                        if (!DesugarCollections.unmodifiableList(ax6Var.r.v).contains(nx6Var2) && (b = ax6Var.r.b(nx6Var2)) != null && (cx6Var = (cx6) b.b) != null && cx6Var.d && !ax6Var.w.contains(nx6Var2)) {
                            ax6Var.o();
                            ax6Var.l();
                            break;
                        }
                    }
                }
                ax6Var.n();
                break;
        }
    }

    @Override // ix6
    public final void f(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).f();
                break;
            case 2:
                ((pw6) dpVar).e();
                break;
            case 3:
                ((ax6) dpVar).n();
                break;
        }
    }

    @Override // ix6
    public final void g(nx6 nx6Var) {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 0:
                ((sv6) dpVar).dismiss();
                break;
            case 2:
                ((pw6) dpVar).dismiss();
                break;
            case 3:
                ax6 ax6Var = (ax6) dpVar;
                ax6Var.r = nx6Var;
                ax6Var.o();
                ax6Var.l();
                break;
        }
    }

    @Override // ix6
    public final void i() {
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                ((fw6) dpVar).q(false);
                break;
            case 3:
                ((ax6) dpVar).n();
                break;
        }
    }

    @Override // ix6
    public final void k(nx6 nx6Var) {
        sw6 sw6Var;
        byte b = this.a;
        dp dpVar = this.b;
        switch (b) {
            case 1:
                fw6 fw6Var = (fw6) dpVar;
                SeekBar seekBar = (SeekBar) fw6Var.i0.get(nx6Var);
                int i = nx6Var.p;
                short s = fw6.G0;
                if (seekBar != null && fw6Var.d0 != nx6Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = ax6.k0;
                ax6 ax6Var = (ax6) dpVar;
                if (ax6Var.N != nx6Var && (sw6Var = (sw6) ax6Var.M.get(nx6Var.c)) != null) {
                    int i3 = sw6Var.v.p;
                    sw6Var.u(i3 == 0);
                    sw6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
