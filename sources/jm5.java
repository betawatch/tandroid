// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jm5 implements cb4 {
    public final /* synthetic */ byte a;
    public final fwa b;
    public eb4 c;
    public cb4 d;
    public Pair e;
    public final cb4 f;

    public jm5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fwa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new e36() : null;
                break;
            default:
                this.b = new fwa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new im5();
                break;
        }
    }

    @Override // cb4
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // cb4
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        cb4 cb4Var = this.b;
        cb4 cb4Var2 = this.f;
        switch (b) {
            case 0:
                cb4 cb4Var3 = this.d;
                if (cb4Var3 == null) {
                    cb4 cb4Var4 = (im5) cb4Var2;
                    o7f.p(cb4Var3 == null);
                    cb4Var4.getClass();
                    if (cb4Var4.c(db4Var)) {
                        cb4Var = cb4Var4;
                    }
                    this.d = cb4Var;
                    ((yd3) db4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        cb4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    cb4 cb4Var5 = this.d;
                    eb4 eb4Var = this.c;
                    eb4Var.getClass();
                    cb4Var5.f(eb4Var);
                }
                break;
            default:
                cb4 cb4Var6 = this.d;
                if (cb4Var6 == null) {
                    cb4 cb4Var7 = (e36) cb4Var2;
                    o7f.p(cb4Var6 == null);
                    cb4Var7.getClass();
                    if (cb4Var7.c(db4Var)) {
                        cb4Var = cb4Var7;
                    }
                    this.d = cb4Var;
                    ((yd3) db4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        cb4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    cb4 cb4Var8 = this.d;
                    eb4 eb4Var2 = this.c;
                    eb4Var2.getClass();
                    cb4Var8.f(eb4Var2);
                }
                break;
        }
        return this.d.b(db4Var, e31Var);
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                if (((im5) cb4Var) != null && tze.a((yd3) db4Var, true)) {
                    return true;
                }
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.f = 0;
                return tze.a(yd3Var, false);
            default:
                e36 e36Var = (e36) cb4Var;
                if (e36Var != null && e36Var.c(db4Var)) {
                    return true;
                }
                ((yd3) db4Var).f = 0;
                return this.b.c(db4Var);
        }
    }

    @Override // cb4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                cb4 cb4Var = this.d;
                if (cb4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    cb4Var.d(j, j2);
                    break;
                }
            default:
                cb4 cb4Var2 = this.d;
                if (cb4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    cb4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // cb4
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.b;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                this.c = eb4Var;
                if (((im5) cb4Var) == null) {
                    this.d = fwaVar;
                    fwaVar.f(eb4Var);
                    break;
                }
                break;
            default:
                this.c = eb4Var;
                if (((e36) cb4Var) == null) {
                    this.d = fwaVar;
                    fwaVar.f(eb4Var);
                    break;
                }
                break;
        }
    }

    @Override // cb4
    public final void release() {
        byte b = this.a;
        cb4 cb4Var = this.f;
        switch (b) {
            case 0:
                im5 im5Var = (im5) cb4Var;
                if (im5Var != null) {
                    im5Var.release();
                    break;
                }
                break;
            default:
                e36 e36Var = (e36) cb4Var;
                if (e36Var != null) {
                    e36Var.release();
                    break;
                }
                break;
        }
    }
}
