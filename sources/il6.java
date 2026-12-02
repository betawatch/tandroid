// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class il6 extends wq4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il6(exb exbVar, byte b) {
        super(exbVar);
        this.f = b;
    }

    @Override // wq4, exb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                exb exbVar = this.e;
                int e = exbVar.e(i, i2, z);
                return e == -1 ? exbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // wq4, exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, bxbVar, z);
                bxbVar.f = true;
                return bxbVar;
            default:
                return super.f(i, bxbVar, z);
        }
    }

    @Override // wq4, exb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                exb exbVar = this.e;
                int k = exbVar.k(i, i2, z);
                return k == -1 ? exbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // wq4, exb
    public final dxb m(int i, dxb dxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, dxbVar, j);
                dxbVar.j = true;
                return dxbVar;
            default:
                return super.m(i, dxbVar, j);
        }
    }
}
