// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r5b extends ij0 {
    public final int I;
    public final cx4 J;
    public long K;
    public boolean L;

    public r5b(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, long j, long j2, long j3, int i2, cx4 cx4Var2) {
        super(ec3Var, kc3Var, cx4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = cx4Var2;
    }

    @Override // pn6
    public final void a() {
        jlb jlbVar = this.r;
        sa7 sa7Var = this.y;
        sa7Var.getClass();
        int i = 0;
        for (saa saaVar : (saa[]) sa7Var.c) {
            if (saaVar.I != 0) {
                saaVar.I = 0L;
                saaVar.C = true;
            }
        }
        z5e K = sa7Var.K(this.I);
        K.g(this.J);
        try {
            long open = jlbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            pg3 pg3Var = new pg3(jlbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    K.a(this.h, 1, (int) j, 0, null);
                    lpg.a(jlbVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = K.f(pg3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            lpg.a(jlbVar);
            throw th;
        }
    }

    @Override // yz6
    public final boolean c() {
        return this.L;
    }

    @Override // pn6
    public final void p() {
    }
}
