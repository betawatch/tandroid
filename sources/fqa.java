// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fqa extends pg0 {
    public final int F;
    public final np4 G;
    public long H;
    public boolean I;

    public fqa(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, int i2, np4 np4Var2) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = np4Var2;
    }

    @Override // wc6
    public final void a() {
        v5b v5bVar = this.r;
        uh2 uh2Var = this.y;
        uh2Var.getClass();
        int i = 0;
        for (pw9 pw9Var : (pw9[]) uh2Var.c) {
            if (pw9Var.I != 0) {
                pw9Var.I = 0L;
                pw9Var.C = true;
            }
        }
        v5c X = uh2Var.X(this.F);
        X.g(this.G);
        try {
            long open = v5bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ob3 ob3Var = new ob3(v5bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    X.a(this.h, 1, (int) j, 0, null);
                    tle.a(v5bVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = X.f(ob3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            tle.a(v5bVar);
            throw th;
        }
    }

    @Override // mo6
    public final boolean d() {
        return this.I;
    }

    @Override // wc6
    public final void c() {
    }
}
