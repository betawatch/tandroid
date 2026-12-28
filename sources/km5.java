// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class km5 implements wb4 {
    public final /* synthetic */ byte a;
    public final pua b;
    public yb4 c;
    public wb4 d;
    public Pair e;
    public final wb4 f;

    public km5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pua(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new l36() : null;
                break;
            default:
                this.b = new pua(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new jm5();
                break;
        }
    }

    @Override // wb4
    public final wb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // wb4
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b = this.a;
        wb4 wb4Var = this.b;
        wb4 wb4Var2 = this.f;
        switch (b) {
            case 0:
                wb4 wb4Var3 = this.d;
                if (wb4Var3 == null) {
                    wb4 wb4Var4 = (jm5) wb4Var2;
                    evh.q(wb4Var3 == null);
                    wb4Var4.getClass();
                    if (wb4Var4.c(xb4Var)) {
                        wb4Var = wb4Var4;
                    }
                    this.d = wb4Var;
                    ((sd3) xb4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        wb4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    wb4 wb4Var5 = this.d;
                    yb4 yb4Var = this.c;
                    yb4Var.getClass();
                    wb4Var5.f(yb4Var);
                }
                break;
            default:
                wb4 wb4Var6 = this.d;
                if (wb4Var6 == null) {
                    wb4 wb4Var7 = (l36) wb4Var2;
                    evh.q(wb4Var6 == null);
                    wb4Var7.getClass();
                    if (wb4Var7.c(xb4Var)) {
                        wb4Var = wb4Var7;
                    }
                    this.d = wb4Var;
                    ((sd3) xb4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        wb4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    wb4 wb4Var8 = this.d;
                    yb4 yb4Var2 = this.c;
                    yb4Var2.getClass();
                    wb4Var8.f(yb4Var2);
                }
                break;
        }
        return this.d.b(xb4Var, o31Var);
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        byte b = this.a;
        wb4 wb4Var = this.f;
        switch (b) {
            case 0:
                if (((jm5) wb4Var) != null && dnh.a((sd3) xb4Var, true)) {
                    return true;
                }
                sd3 sd3Var = (sd3) xb4Var;
                sd3Var.f = 0;
                return dnh.a(sd3Var, false);
            default:
                l36 l36Var = (l36) wb4Var;
                if (l36Var != null && l36Var.c(xb4Var)) {
                    return true;
                }
                ((sd3) xb4Var).f = 0;
                return this.b.c(xb4Var);
        }
    }

    @Override // wb4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                wb4 wb4Var = this.d;
                if (wb4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    wb4Var.d(j, j2);
                    break;
                }
            default:
                wb4 wb4Var2 = this.d;
                if (wb4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    wb4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // wb4
    public final List e() {
        byte b = this.a;
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        byte b = this.a;
        pua puaVar = this.b;
        wb4 wb4Var = this.f;
        switch (b) {
            case 0:
                this.c = yb4Var;
                if (((jm5) wb4Var) == null) {
                    this.d = puaVar;
                    puaVar.f(yb4Var);
                    break;
                }
                break;
            default:
                this.c = yb4Var;
                if (((l36) wb4Var) == null) {
                    this.d = puaVar;
                    puaVar.f(yb4Var);
                    break;
                }
                break;
        }
    }

    @Override // wb4
    public final void release() {
        byte b = this.a;
        wb4 wb4Var = this.f;
        switch (b) {
            case 0:
                jm5 jm5Var = (jm5) wb4Var;
                if (jm5Var != null) {
                    jm5Var.release();
                    break;
                }
                break;
            default:
                l36 l36Var = (l36) wb4Var;
                if (l36Var != null) {
                    l36Var.release();
                    break;
                }
                break;
        }
    }
}
