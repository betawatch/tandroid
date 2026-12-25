// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mv6 extends tx4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mv6(lbc lbcVar, byte b) {
        super(lbcVar);
        this.f = b;
    }

    @Override // tx4, lbc
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                lbc lbcVar = this.e;
                int e = lbcVar.e(i, i2, z);
                return e == -1 ? lbcVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // tx4, lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, ibcVar, z);
                ibcVar.f = true;
                return ibcVar;
            default:
                return super.f(i, ibcVar, z);
        }
    }

    @Override // tx4, lbc
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                lbc lbcVar = this.e;
                int k = lbcVar.k(i, i2, z);
                return k == -1 ? lbcVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // tx4, lbc
    public final kbc m(int i, kbc kbcVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, kbcVar, j);
                kbcVar.j = true;
                return kbcVar;
            default:
                return super.m(i, kbcVar, j);
        }
    }
}
