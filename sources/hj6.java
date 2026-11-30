// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hj6 extends vp4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj6(qub qubVar, byte b) {
        super(qubVar);
        this.f = b;
    }

    @Override // vp4, qub
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                qub qubVar = this.e;
                int e = qubVar.e(i, i2, z);
                return e == -1 ? qubVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // vp4, qub
    public final nub f(int i, nub nubVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, nubVar, z);
                nubVar.f = true;
                return nubVar;
            default:
                return super.f(i, nubVar, z);
        }
    }

    @Override // vp4, qub
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                qub qubVar = this.e;
                int k = qubVar.k(i, i2, z);
                return k == -1 ? qubVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // vp4, qub
    public final pub m(int i, pub pubVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, pubVar, j);
                pubVar.j = true;
                return pubVar;
            default:
                return super.m(i, pubVar, j);
        }
    }
}
