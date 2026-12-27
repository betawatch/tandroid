// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s4b extends ij0 {
    public final int I;
    public final bx4 J;
    public long K;
    public boolean L;

    public s4b(dc3 dc3Var, jc3 jc3Var, bx4 bx4Var, int i, Object obj, long j, long j2, long j3, int i2, bx4 bx4Var2) {
        super(dc3Var, jc3Var, bx4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = bx4Var2;
    }

    @Override // nn6
    public final void a() {
        kkb kkbVar = this.r;
        ea7 ea7Var = this.y;
        ea7Var.getClass();
        int i = 0;
        for (t9a t9aVar : (t9a[]) ea7Var.c) {
            if (t9aVar.I != 0) {
                t9aVar.I = 0L;
                t9aVar.C = true;
            }
        }
        m4e K = ea7Var.K(this.I);
        K.g(this.J);
        try {
            long open = kkbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            og3 og3Var = new og3(kkbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    K.a(this.h, 1, (int) j, 0, null);
                    xng.a(kkbVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = K.f(og3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            xng.a(kkbVar);
            throw th;
        }
    }

    @Override // kz6
    public final boolean c() {
        return this.L;
    }

    @Override // nn6
    public final void p() {
    }
}
