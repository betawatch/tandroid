// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class iy6 extends b07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp b;

    public /* synthetic */ iy6(pp ppVar, byte b) {
        this.a = b;
        this.b = ppVar;
    }

    @Override // b07
    public final void d(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).f();
                break;
            case 2:
                ((iz6) ppVar).e();
                break;
            case 3:
                ((tz6) ppVar).n();
                break;
        }
    }

    @Override // b07
    public final void e(g07 g07Var) {
        nz3 b;
        vz6 vz6Var;
        byte b2 = this.a;
        pp ppVar = this.b;
        switch (b2) {
            case 0:
                ((ly6) ppVar).f();
                break;
            case 1:
                ((yy6) ppVar).q(true);
                break;
            case 2:
                ((iz6) ppVar).e();
                break;
            default:
                tz6 tz6Var = (tz6) ppVar;
                if (g07Var == tz6Var.r && g07.a() != null) {
                    f07 f07Var = g07Var.a;
                    i07.b();
                    for (g07 g07Var2 : DesugarCollections.unmodifiableList(f07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(tz6Var.r.v).contains(g07Var2) && (b = tz6Var.r.b(g07Var2)) != null && (vz6Var = (vz6) b.b) != null && vz6Var.d && !tz6Var.w.contains(g07Var2)) {
                            tz6Var.o();
                            tz6Var.l();
                            break;
                        }
                    }
                }
                tz6Var.n();
                break;
        }
    }

    @Override // b07
    public final void f(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).f();
                break;
            case 2:
                ((iz6) ppVar).e();
                break;
            case 3:
                ((tz6) ppVar).n();
                break;
        }
    }

    @Override // b07
    public final void g(g07 g07Var) {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 0:
                ((ly6) ppVar).dismiss();
                break;
            case 2:
                ((iz6) ppVar).dismiss();
                break;
            case 3:
                tz6 tz6Var = (tz6) ppVar;
                tz6Var.r = g07Var;
                tz6Var.o();
                tz6Var.l();
                break;
        }
    }

    @Override // b07
    public final void i() {
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                ((yy6) ppVar).q(false);
                break;
            case 3:
                ((tz6) ppVar).n();
                break;
        }
    }

    @Override // b07
    public final void k(g07 g07Var) {
        lz6 lz6Var;
        byte b = this.a;
        pp ppVar = this.b;
        switch (b) {
            case 1:
                yy6 yy6Var = (yy6) ppVar;
                SeekBar seekBar = (SeekBar) yy6Var.i0.get(g07Var);
                int i = g07Var.p;
                short s = yy6.G0;
                if (seekBar != null && yy6Var.d0 != g07Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = tz6.k0;
                tz6 tz6Var = (tz6) ppVar;
                if (tz6Var.N != g07Var && (lz6Var = (lz6) tz6Var.M.get(g07Var.c)) != null) {
                    int i3 = lz6Var.v.p;
                    lz6Var.u(i3 == 0);
                    lz6Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
