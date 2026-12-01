// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lra extends ah0 {
    public final int F;
    public final kq4 G;
    public long H;
    public boolean I;

    public lra(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, long j, long j2, long j3, int i2, kq4 kq4Var2) {
        super(n83Var, t83Var, kq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = kq4Var2;
    }

    @Override // ud6
    public final void a() {
        a7b a7bVar = this.r;
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        int i = 0;
        for (rx9 rx9Var : (rx9[]) ni2Var.c) {
            if (rx9Var.I != 0) {
                rx9Var.I = 0L;
                rx9Var.C = true;
            }
        }
        a7c R = ni2Var.R(this.F);
        R.g(this.G);
        try {
            long open = a7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ic3 ic3Var = new ic3(a7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    R.a(this.h, 1, (int) j, 0, null);
                    cne.a(a7bVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = R.f(ic3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            cne.a(a7bVar);
            throw th;
        }
    }

    @Override // lp6
    public final boolean c() {
        return this.I;
    }

    @Override // ud6
    public final void e() {
    }
}
