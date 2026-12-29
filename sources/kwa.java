// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kwa extends pi0 {
    public final int I;
    public final et4 J;
    public long K;
    public boolean L;

    public kwa(i93 i93Var, o93 o93Var, et4 et4Var, int i, Object obj, long j, long j2, long j3, int i2, et4 et4Var2) {
        super(i93Var, o93Var, et4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = et4Var2;
    }

    @Override // nh6
    public final void a() {
        vbb vbbVar = this.r;
        c57 c57Var = this.y;
        c57Var.getClass();
        int i = 0;
        for (w2a w2aVar : (w2a[]) c57Var.c) {
            if (w2aVar.I != 0) {
                w2aVar.I = 0L;
                w2aVar.C = true;
            }
        }
        e0f L = c57Var.L(this.I);
        L.g(this.J);
        try {
            long open = vbbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            td3 td3Var = new td3(vbbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    L.a(this.h, 1, (int) j, 0, null);
                    zjh.a(vbbVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = L.f(td3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            zjh.a(vbbVar);
            throw th;
        }
    }

    @Override // hu6
    public final boolean c() {
        return this.L;
    }

    @Override // nh6
    public final void e() {
    }
}
