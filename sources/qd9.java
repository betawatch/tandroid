// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qd9 extends wx4 {
    public final aba b;
    public final lv3 c;
    public final AtomicBoolean d;

    public qd9(aba abaVar) {
        super(abaVar);
        this.b = abaVar;
        this.c = new lv3();
        this.d = new AtomicBoolean(false);
    }

    @Override // wx4, vmc
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        h().a(j, i, i2, i3, umcVar);
    }

    @Override // wx4, vmc
    public final void b(ye8 ye8Var, int i, int i2) {
        h().b(ye8Var, i, i2);
    }

    @Override // wx4, vmc
    public final int c(ec3 ec3Var, int i, boolean z) {
        return h().c(ec3Var, i, z);
    }

    @Override // wx4, vmc
    public final void e(int i, ye8 ye8Var) {
        h().e(i, ye8Var);
    }

    @Override // wx4, vmc
    public final int f(ec3 ec3Var, int i, boolean z) {
        return h().f(ec3Var, i, z);
    }

    public final vmc h() {
        return this.d.get() ? this.c : this.b;
    }
}
