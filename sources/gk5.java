// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gk5 implements ia4 {
    public final /* synthetic */ byte a;
    public final aua b;
    public ka4 c;
    public ia4 d;
    public Pair e;
    public final ia4 f;

    public gk5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new aua(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new a16() : null;
                break;
            default:
                this.b = new aua(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new fk5();
                break;
        }
    }

    @Override // ia4
    public final ia4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.a;
        ia4 ia4Var = this.b;
        ia4 ia4Var2 = this.f;
        switch (b) {
            case 0:
                ia4 ia4Var3 = this.d;
                if (ia4Var3 == null) {
                    ia4 ia4Var4 = (fk5) ia4Var2;
                    u4f.p(ia4Var3 == null);
                    ia4Var4.getClass();
                    if (ia4Var4.c(ja4Var)) {
                        ia4Var = ia4Var4;
                    }
                    this.d = ia4Var;
                    ((hd3) ja4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        ia4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ia4 ia4Var5 = this.d;
                    ka4 ka4Var = this.c;
                    ka4Var.getClass();
                    ia4Var5.f(ka4Var);
                }
                break;
            default:
                ia4 ia4Var6 = this.d;
                if (ia4Var6 == null) {
                    ia4 ia4Var7 = (a16) ia4Var2;
                    u4f.p(ia4Var6 == null);
                    ia4Var7.getClass();
                    if (ia4Var7.c(ja4Var)) {
                        ia4Var = ia4Var7;
                    }
                    this.d = ia4Var;
                    ((hd3) ja4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        ia4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    ia4 ia4Var8 = this.d;
                    ka4 ka4Var2 = this.c;
                    ka4Var2.getClass();
                    ia4Var8.f(ka4Var2);
                }
                break;
        }
        return this.d.b(ja4Var, z21Var);
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        byte b = this.a;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                if (((fk5) ia4Var) != null && uwe.a((hd3) ja4Var, true)) {
                    return true;
                }
                hd3 hd3Var = (hd3) ja4Var;
                hd3Var.f = 0;
                return uwe.a(hd3Var, false);
            default:
                a16 a16Var = (a16) ia4Var;
                if (a16Var != null && a16Var.c(ja4Var)) {
                    return true;
                }
                ((hd3) ja4Var).f = 0;
                return this.b.c(ja4Var);
        }
    }

    @Override // ia4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                ia4 ia4Var = this.d;
                if (ia4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    ia4Var.d(j, j2);
                    break;
                }
            default:
                ia4 ia4Var2 = this.d;
                if (ia4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    ia4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // ia4
    public final List e() {
        byte b = this.a;
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        aua auaVar = this.b;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                this.c = ka4Var;
                if (((fk5) ia4Var) == null) {
                    this.d = auaVar;
                    auaVar.f(ka4Var);
                    break;
                }
                break;
            default:
                this.c = ka4Var;
                if (((a16) ia4Var) == null) {
                    this.d = auaVar;
                    auaVar.f(ka4Var);
                    break;
                }
                break;
        }
    }

    @Override // ia4
    public final void release() {
        byte b = this.a;
        ia4 ia4Var = this.f;
        switch (b) {
            case 0:
                fk5 fk5Var = (fk5) ia4Var;
                if (fk5Var != null) {
                    fk5Var.release();
                    break;
                }
                break;
            default:
                a16 a16Var = (a16) ia4Var;
                if (a16Var != null) {
                    a16Var.release();
                    break;
                }
                break;
        }
    }
}
