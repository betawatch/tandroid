// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sj5 implements fa4 {
    public final /* synthetic */ byte a;
    public final bsa b;
    public ha4 c;
    public fa4 d;
    public Pair e;
    public final fa4 f;

    public sj5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bsa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new m06() : null;
                break;
            default:
                this.b = new bsa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new rj5();
                break;
        }
    }

    @Override // fa4
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        byte b = this.a;
        fa4 fa4Var = this.b;
        fa4 fa4Var2 = this.f;
        switch (b) {
            case 0:
                fa4 fa4Var3 = this.d;
                if (fa4Var3 == null) {
                    fa4 fa4Var4 = (rj5) fa4Var2;
                    v2f.p(fa4Var3 == null);
                    fa4Var4.getClass();
                    if (fa4Var4.c(ga4Var)) {
                        fa4Var = fa4Var4;
                    }
                    this.d = fa4Var;
                    ((cd3) ga4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        fa4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    fa4 fa4Var5 = this.d;
                    ha4 ha4Var = this.c;
                    ha4Var.getClass();
                    fa4Var5.f(ha4Var);
                }
                break;
            default:
                fa4 fa4Var6 = this.d;
                if (fa4Var6 == null) {
                    fa4 fa4Var7 = (m06) fa4Var2;
                    v2f.p(fa4Var6 == null);
                    fa4Var7.getClass();
                    if (fa4Var7.c(ga4Var)) {
                        fa4Var = fa4Var7;
                    }
                    this.d = fa4Var;
                    ((cd3) ga4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        fa4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    fa4 fa4Var8 = this.d;
                    ha4 ha4Var2 = this.c;
                    ha4Var2.getClass();
                    fa4Var8.f(ha4Var2);
                }
                break;
        }
        return this.d.b(ga4Var, u21Var);
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                if (((rj5) fa4Var) != null && zue.a((cd3) ga4Var, true)) {
                    return true;
                }
                cd3 cd3Var = (cd3) ga4Var;
                cd3Var.f = 0;
                return zue.a(cd3Var, false);
            default:
                m06 m06Var = (m06) fa4Var;
                if (m06Var != null && m06Var.c(ga4Var)) {
                    return true;
                }
                ((cd3) ga4Var).f = 0;
                return this.b.c(ga4Var);
        }
    }

    @Override // fa4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                fa4 fa4Var = this.d;
                if (fa4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    fa4Var.d(j, j2);
                    break;
                }
            default:
                fa4 fa4Var2 = this.d;
                if (fa4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    fa4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // fa4
    public final List e() {
        byte b = this.a;
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                this.c = ha4Var;
                if (((rj5) fa4Var) == null) {
                    this.d = bsaVar;
                    bsaVar.f(ha4Var);
                    break;
                }
                break;
            default:
                this.c = ha4Var;
                if (((m06) fa4Var) == null) {
                    this.d = bsaVar;
                    bsaVar.f(ha4Var);
                    break;
                }
                break;
        }
    }

    @Override // fa4
    public final void release() {
        byte b = this.a;
        fa4 fa4Var = this.f;
        switch (b) {
            case 0:
                rj5 rj5Var = (rj5) fa4Var;
                if (rj5Var != null) {
                    rj5Var.release();
                    break;
                }
                break;
            default:
                m06 m06Var = (m06) fa4Var;
                if (m06Var != null) {
                    m06Var.release();
                    break;
                }
                break;
        }
    }
}
