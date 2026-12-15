// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uo6 extends ss4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uo6(a2c a2cVar, byte b) {
        super(a2cVar);
        this.f = b;
    }

    @Override // ss4, a2c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                a2c a2cVar = this.e;
                int e = a2cVar.e(i, i2, z);
                return e == -1 ? a2cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // ss4, a2c
    public final x1c f(int i, x1c x1cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, x1cVar, z);
                x1cVar.f = true;
                return x1cVar;
            default:
                return super.f(i, x1cVar, z);
        }
    }

    @Override // ss4, a2c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                a2c a2cVar = this.e;
                int k = a2cVar.k(i, i2, z);
                return k == -1 ? a2cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // ss4, a2c
    public final z1c m(int i, z1c z1cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, z1cVar, j);
                z1cVar.j = true;
                return z1cVar;
            default:
                return super.m(i, z1cVar, j);
        }
    }
}
