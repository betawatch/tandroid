// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class awa extends zh0 {
    public final int F;
    public final fs4 G;
    public long H;
    public boolean I;

    public awa(ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, int i, Object obj, long j, long j2, long j3, int i2, fs4 fs4Var2) {
        super(ca3Var, ia3Var, fs4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = fs4Var2;
    }

    @Override // eh6
    public final void a() {
        ubb ubbVar = this.r;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        int i = 0;
        for (s1a s1aVar : (s1a[]) vj2Var.c) {
            if (s1aVar.I != 0) {
                s1aVar.I = 0L;
                s1aVar.C = true;
            }
        }
        wbc P = vj2Var.P(this.F);
        P.g(this.G);
        try {
            long open = ubbVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            yd3 yd3Var = new yd3(ubbVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    P.a(this.h, 1, (int) j, 0, null);
                    gse.a(ubbVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = P.f(yd3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            gse.a(ubbVar);
            throw th;
        }
    }

    @Override // vs6
    public final boolean d() {
        return this.I;
    }

    @Override // eh6
    public final void c() {
    }
}
