// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gm5 implements bb4 {
    public final /* synthetic */ byte a;
    public final cwa b;
    public db4 c;
    public bb4 d;
    public Pair e;
    public final bb4 f;

    public gm5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new cwa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new b36() : null;
                break;
            default:
                this.b = new cwa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new fm5();
                break;
        }
    }

    @Override // bb4
    public final bb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b = this.a;
        bb4 bb4Var = this.b;
        bb4 bb4Var2 = this.f;
        switch (b) {
            case 0:
                bb4 bb4Var3 = this.d;
                if (bb4Var3 == null) {
                    bb4 bb4Var4 = (fm5) bb4Var2;
                    k7f.p(bb4Var3 == null);
                    bb4Var4.getClass();
                    if (bb4Var4.c(cb4Var)) {
                        bb4Var = bb4Var4;
                    }
                    this.d = bb4Var;
                    ((yd3) cb4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        bb4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    bb4 bb4Var5 = this.d;
                    db4 db4Var = this.c;
                    db4Var.getClass();
                    bb4Var5.f(db4Var);
                }
                break;
            default:
                bb4 bb4Var6 = this.d;
                if (bb4Var6 == null) {
                    bb4 bb4Var7 = (b36) bb4Var2;
                    k7f.p(bb4Var6 == null);
                    bb4Var7.getClass();
                    if (bb4Var7.c(cb4Var)) {
                        bb4Var = bb4Var7;
                    }
                    this.d = bb4Var;
                    ((yd3) cb4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        bb4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    bb4 bb4Var8 = this.d;
                    db4 db4Var2 = this.c;
                    db4Var2.getClass();
                    bb4Var8.f(db4Var2);
                }
                break;
        }
        return this.d.b(cb4Var, e31Var);
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        byte b = this.a;
        bb4 bb4Var = this.f;
        switch (b) {
            case 0:
                if (((fm5) bb4Var) != null && pze.a((yd3) cb4Var, true)) {
                    return true;
                }
                yd3 yd3Var = (yd3) cb4Var;
                yd3Var.f = 0;
                return pze.a(yd3Var, false);
            default:
                b36 b36Var = (b36) bb4Var;
                if (b36Var != null && b36Var.c(cb4Var)) {
                    return true;
                }
                ((yd3) cb4Var).f = 0;
                return this.b.c(cb4Var);
        }
    }

    @Override // bb4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                bb4 bb4Var = this.d;
                if (bb4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    bb4Var.d(j, j2);
                    break;
                }
            default:
                bb4 bb4Var2 = this.d;
                if (bb4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    bb4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // bb4
    public final List e() {
        byte b = this.a;
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        byte b = this.a;
        cwa cwaVar = this.b;
        bb4 bb4Var = this.f;
        switch (b) {
            case 0:
                this.c = db4Var;
                if (((fm5) bb4Var) == null) {
                    this.d = cwaVar;
                    cwaVar.f(db4Var);
                    break;
                }
                break;
            default:
                this.c = db4Var;
                if (((b36) bb4Var) == null) {
                    this.d = cwaVar;
                    cwaVar.f(db4Var);
                    break;
                }
                break;
        }
    }

    @Override // bb4
    public final void release() {
        byte b = this.a;
        bb4 bb4Var = this.f;
        switch (b) {
            case 0:
                fm5 fm5Var = (fm5) bb4Var;
                if (fm5Var != null) {
                    fm5Var.release();
                    break;
                }
                break;
            default:
                b36 b36Var = (b36) bb4Var;
                if (b36Var != null) {
                    b36Var.release();
                    break;
                }
                break;
        }
    }
}
