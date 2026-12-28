// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qua extends pi0 {
    public final int I;
    public final dt4 J;
    public long K;
    public boolean L;

    public qua(h93 h93Var, n93 n93Var, dt4 dt4Var, int i, Object obj, long j, long j2, long j3, int i2, dt4 dt4Var2) {
        super(h93Var, n93Var, dt4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = dt4Var2;
    }

    @Override // jh6
    public final void a() {
        cab cabVar = this.r;
        v37 v37Var = this.y;
        v37Var.getClass();
        int i = 0;
        for (d1a d1aVar : (d1a[]) v37Var.c) {
            if (d1aVar.I != 0) {
                d1aVar.I = 0L;
                d1aVar.C = true;
            }
        }
        axe L = v37Var.L(this.I);
        L.g(this.J);
        try {
            long open = cabVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            sd3 sd3Var = new sd3(cabVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    L.a(this.h, 1, (int) j, 0, null);
                    ggh.a(cabVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = L.f(sd3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            ggh.a(cabVar);
            throw th;
        }
    }

    @Override // at6
    public final boolean c() {
        return this.L;
    }

    @Override // jh6
    public final void e() {
    }
}
