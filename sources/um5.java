// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class um5 implements za4 {
    public final /* synthetic */ byte a;
    public final eya b;
    public bb4 c;
    public za4 d;
    public Pair e;
    public final za4 f;

    public um5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eya(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new p36() : null;
                break;
            default:
                this.b = new eya(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new tm5();
                break;
        }
    }

    @Override // za4
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b = this.a;
        za4 za4Var = this.b;
        za4 za4Var2 = this.f;
        switch (b) {
            case 0:
                za4 za4Var3 = this.d;
                if (za4Var3 == null) {
                    za4 za4Var4 = (tm5) za4Var2;
                    uaf.p(za4Var3 == null);
                    za4Var4.getClass();
                    if (za4Var4.c(ab4Var)) {
                        za4Var = za4Var4;
                    }
                    this.d = za4Var;
                    ((sd3) ab4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        za4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    za4 za4Var5 = this.d;
                    bb4 bb4Var = this.c;
                    bb4Var.getClass();
                    za4Var5.f(bb4Var);
                }
                break;
            default:
                za4 za4Var6 = this.d;
                if (za4Var6 == null) {
                    za4 za4Var7 = (p36) za4Var2;
                    uaf.p(za4Var6 == null);
                    za4Var7.getClass();
                    if (za4Var7.c(ab4Var)) {
                        za4Var = za4Var7;
                    }
                    this.d = za4Var;
                    ((sd3) ab4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        za4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    za4 za4Var8 = this.d;
                    bb4 bb4Var2 = this.c;
                    bb4Var2.getClass();
                    za4Var8.f(bb4Var2);
                }
                break;
        }
        return this.d.b(ab4Var, b31Var);
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                if (((tm5) za4Var) != null && u2f.a((sd3) ab4Var, true)) {
                    return true;
                }
                sd3 sd3Var = (sd3) ab4Var;
                sd3Var.f = 0;
                return u2f.a(sd3Var, false);
            default:
                p36 p36Var = (p36) za4Var;
                if (p36Var != null && p36Var.c(ab4Var)) {
                    return true;
                }
                ((sd3) ab4Var).f = 0;
                return this.b.c(ab4Var);
        }
    }

    @Override // za4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                za4 za4Var = this.d;
                if (za4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    za4Var.d(j, j2);
                    break;
                }
            default:
                za4 za4Var2 = this.d;
                if (za4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    za4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // za4
    public final List e() {
        byte b = this.a;
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        eya eyaVar = this.b;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                this.c = bb4Var;
                if (((tm5) za4Var) == null) {
                    this.d = eyaVar;
                    eyaVar.f(bb4Var);
                    break;
                }
                break;
            default:
                this.c = bb4Var;
                if (((p36) za4Var) == null) {
                    this.d = eyaVar;
                    eyaVar.f(bb4Var);
                    break;
                }
                break;
        }
    }

    @Override // za4
    public final void release() {
        byte b = this.a;
        za4 za4Var = this.f;
        switch (b) {
            case 0:
                tm5 tm5Var = (tm5) za4Var;
                if (tm5Var != null) {
                    tm5Var.release();
                    break;
                }
                break;
            default:
                p36 p36Var = (p36) za4Var;
                if (p36Var != null) {
                    p36Var.release();
                    break;
                }
                break;
        }
    }
}
