// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qh5 implements h94 {
    public final /* synthetic */ byte a;
    public final fpa b;
    public j94 c;
    public h94 d;
    public Pair e;
    public final h94 f;

    public qh5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fpa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new ly5() : null;
                break;
            default:
                this.b = new fpa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new ph5();
                break;
        }
    }

    @Override // h94
    public final h94 a() {
        byte b = this.a;
        return this;
    }

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        byte b = this.a;
        h94 h94Var = this.b;
        h94 h94Var2 = this.f;
        switch (b) {
            case 0:
                h94 h94Var3 = this.d;
                if (h94Var3 == null) {
                    h94 h94Var4 = (ph5) h94Var2;
                    kze.p(h94Var3 == null);
                    h94Var4.getClass();
                    if (h94Var4.c(i94Var)) {
                        h94Var = h94Var4;
                    }
                    this.d = h94Var;
                    ((kc3) i94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        h94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    h94 h94Var5 = this.d;
                    j94 j94Var = this.c;
                    j94Var.getClass();
                    h94Var5.f(j94Var);
                }
                break;
            default:
                h94 h94Var6 = this.d;
                if (h94Var6 == null) {
                    h94 h94Var7 = (ly5) h94Var2;
                    kze.p(h94Var6 == null);
                    h94Var7.getClass();
                    if (h94Var7.c(i94Var)) {
                        h94Var = h94Var7;
                    }
                    this.d = h94Var;
                    ((kc3) i94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        h94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    h94 h94Var8 = this.d;
                    j94 j94Var2 = this.c;
                    j94Var2.getClass();
                    h94Var8.f(j94Var2);
                }
                break;
        }
        return this.d.b(i94Var, v21Var);
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        byte b = this.a;
        h94 h94Var = this.f;
        switch (b) {
            case 0:
                if (((ph5) h94Var) != null && qre.a((kc3) i94Var, true)) {
                    return true;
                }
                kc3 kc3Var = (kc3) i94Var;
                kc3Var.f = 0;
                return qre.a(kc3Var, false);
            default:
                ly5 ly5Var = (ly5) h94Var;
                if (ly5Var != null && ly5Var.c(i94Var)) {
                    return true;
                }
                ((kc3) i94Var).f = 0;
                return this.b.c(i94Var);
        }
    }

    @Override // h94
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                h94 h94Var = this.d;
                if (h94Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    h94Var.d(j, j2);
                    break;
                }
            default:
                h94 h94Var2 = this.d;
                if (h94Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    h94Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // h94
    public final List e() {
        byte b = this.a;
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        h94 h94Var = this.f;
        switch (b) {
            case 0:
                this.c = j94Var;
                if (((ph5) h94Var) == null) {
                    this.d = fpaVar;
                    fpaVar.f(j94Var);
                    break;
                }
                break;
            default:
                this.c = j94Var;
                if (((ly5) h94Var) == null) {
                    this.d = fpaVar;
                    fpaVar.f(j94Var);
                    break;
                }
                break;
        }
    }

    @Override // h94
    public final void release() {
        byte b = this.a;
        h94 h94Var = this.f;
        switch (b) {
            case 0:
                ph5 ph5Var = (ph5) h94Var;
                if (ph5Var != null) {
                    ph5Var.release();
                    break;
                }
                break;
            default:
                ly5 ly5Var = (ly5) h94Var;
                if (ly5Var != null) {
                    ly5Var.release();
                    break;
                }
                break;
        }
    }
}
