// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mra extends ah0 {
    public final int F;
    public final jq4 G;
    public long H;
    public boolean I;

    public mra(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, long j, long j2, long j3, int i2, jq4 jq4Var2) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = jq4Var2;
    }

    @Override // td6
    public final void a() {
        b7b b7bVar = this.r;
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        int i = 0;
        for (sx9 sx9Var : (sx9[]) ni2Var.c) {
            if (sx9Var.I != 0) {
                sx9Var.I = 0L;
                sx9Var.C = true;
            }
        }
        c7c R = ni2Var.R(this.F);
        R.g(this.G);
        try {
            long open = b7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ic3 ic3Var = new ic3(b7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    R.a(this.h, 1, (int) j, 0, null);
                    dne.a(b7bVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = R.f(ic3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            dne.a(b7bVar);
            throw th;
        }
    }

    @Override // kp6
    public final boolean c() {
        return this.I;
    }

    @Override // td6
    public final void e() {
    }
}
