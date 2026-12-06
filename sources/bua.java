// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bua extends sh0 {
    public final int F;
    public final or4 G;
    public long H;
    public boolean I;

    public bua(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, long j, long j2, long j3, int i2, or4 or4Var2) {
        super(l93Var, r93Var, or4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = or4Var2;
    }

    @Override // ef6
    public final void a() {
        q9b q9bVar = this.r;
        fj2 fj2Var = this.y;
        fj2Var.getClass();
        int i = 0;
        for (a0a a0aVar : (a0a[]) fj2Var.c) {
            if (a0aVar.I != 0) {
                a0aVar.I = 0L;
                a0aVar.C = true;
            }
        }
        p9c P = fj2Var.P(this.F);
        P.g(this.G);
        try {
            long open = q9bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            hd3 hd3Var = new hd3(q9bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    P.a(this.h, 1, (int) j, 0, null);
                    wpe.a(q9bVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = P.f(hd3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            wpe.a(q9bVar);
            throw th;
        }
    }

    @Override // wq6
    public final boolean d() {
        return this.I;
    }

    @Override // ef6
    public final void c() {
    }
}
