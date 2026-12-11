// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sua extends zh0 {
    public final int F;
    public final sr4 G;
    public long H;
    public boolean I;

    public sua(o93 o93Var, u93 u93Var, sr4 sr4Var, int i, Object obj, long j, long j2, long j3, int i2, sr4 sr4Var2) {
        super(o93Var, u93Var, sr4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = sr4Var2;
    }

    @Override // ig6
    public final void a() {
        hab habVar = this.r;
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        int i = 0;
        for (m0a m0aVar : (m0a[]) jj2Var.c) {
            if (m0aVar.I != 0) {
                m0aVar.I = 0L;
                m0aVar.C = true;
            }
        }
        dac Q = jj2Var.Q(this.F);
        Q.g(this.G);
        try {
            long open = habVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            kd3 kd3Var = new kd3(habVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    Q.a(this.h, 1, (int) j, 0, null);
                    hqe.a(habVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = Q.f(kd3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            hqe.a(habVar);
            throw th;
        }
    }

    @Override // as6
    public final boolean d() {
        return this.I;
    }

    @Override // ig6
    public final void c() {
    }
}
