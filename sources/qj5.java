// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qj5 implements ea4 {
    public final /* synthetic */ byte a;
    public final asa b;
    public ga4 c;
    public ea4 d;
    public Pair e;
    public final ea4 f;

    public qj5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new asa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new k06() : null;
                break;
            default:
                this.b = new asa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new pj5();
                break;
        }
    }

    @Override // ea4
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b = this.a;
        ea4 ea4Var = this.b;
        ea4 ea4Var2 = this.f;
        switch (b) {
            case 0:
                ea4 ea4Var3 = this.d;
                if (ea4Var3 == null) {
                    ea4 ea4Var4 = (pj5) ea4Var2;
                    v2f.p(ea4Var3 == null);
                    ea4Var4.getClass();
                    if (ea4Var4.c(fa4Var)) {
                        ea4Var = ea4Var4;
                    }
                    this.d = ea4Var;
                    ((bd3) fa4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        ea4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ea4 ea4Var5 = this.d;
                    ga4 ga4Var = this.c;
                    ga4Var.getClass();
                    ea4Var5.f(ga4Var);
                }
                break;
            default:
                ea4 ea4Var6 = this.d;
                if (ea4Var6 == null) {
                    ea4 ea4Var7 = (k06) ea4Var2;
                    v2f.p(ea4Var6 == null);
                    ea4Var7.getClass();
                    if (ea4Var7.c(fa4Var)) {
                        ea4Var = ea4Var7;
                    }
                    this.d = ea4Var;
                    ((bd3) fa4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        ea4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ea4 ea4Var8 = this.d;
                    ga4 ga4Var2 = this.c;
                    ga4Var2.getClass();
                    ea4Var8.f(ga4Var2);
                }
                break;
        }
        return this.d.b(fa4Var, t21Var);
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                if (((pj5) ea4Var) != null && zue.a((bd3) fa4Var, true)) {
                    return true;
                }
                bd3 bd3Var = (bd3) fa4Var;
                bd3Var.f = 0;
                return zue.a(bd3Var, false);
            default:
                k06 k06Var = (k06) ea4Var;
                if (k06Var != null && k06Var.c(fa4Var)) {
                    return true;
                }
                ((bd3) fa4Var).f = 0;
                return this.b.c(fa4Var);
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                ea4 ea4Var = this.d;
                if (ea4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    ea4Var.d(j, j2);
                    break;
                }
            default:
                ea4 ea4Var2 = this.d;
                if (ea4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    ea4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // ea4
    public final List e() {
        byte b = this.a;
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        asa asaVar = this.b;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                this.c = ga4Var;
                if (((pj5) ea4Var) == null) {
                    this.d = asaVar;
                    asaVar.f(ga4Var);
                    break;
                }
                break;
            default:
                this.c = ga4Var;
                if (((k06) ea4Var) == null) {
                    this.d = asaVar;
                    asaVar.f(ga4Var);
                    break;
                }
                break;
        }
    }

    @Override // ea4
    public final void release() {
        byte b = this.a;
        ea4 ea4Var = this.f;
        switch (b) {
            case 0:
                pj5 pj5Var = (pj5) ea4Var;
                if (pj5Var != null) {
                    pj5Var.release();
                    break;
                }
                break;
            default:
                k06 k06Var = (k06) ea4Var;
                if (k06Var != null) {
                    k06Var.release();
                    break;
                }
                break;
        }
    }
}
