// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dwa extends zh0 {
    public final int F;
    public final hs4 G;
    public long H;
    public boolean I;

    public dwa(ca3 ca3Var, ia3 ia3Var, hs4 hs4Var, int i, Object obj, long j, long j2, long j3, int i2, hs4 hs4Var2) {
        super(ca3Var, ia3Var, hs4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = hs4Var2;
    }

    @Override // gh6
    public final void a() {
        xbb xbbVar = this.r;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        int i = 0;
        for (v1a v1aVar : (v1a[]) vj2Var.c) {
            if (v1aVar.I != 0) {
                v1aVar.I = 0L;
                v1aVar.C = true;
            }
        }
        dcc P = vj2Var.P(this.F);
        P.g(this.G);
        try {
            long open = xbbVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            yd3 yd3Var = new yd3(xbbVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    P.a(this.h, 1, (int) j, 0, null);
                    qse.a(xbbVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = P.f(yd3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            qse.a(xbbVar);
            throw th;
        }
    }

    @Override // xs6
    public final boolean d() {
        return this.I;
    }

    @Override // gh6
    public final void c() {
    }
}
