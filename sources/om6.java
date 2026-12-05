// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class om6 extends zr4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om6(nzb nzbVar, byte b) {
        super(nzbVar);
        this.f = b;
    }

    @Override // zr4, nzb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nzb nzbVar = this.e;
                int e = nzbVar.e(i, i2, z);
                return e == -1 ? nzbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // zr4, nzb
    public final kzb f(int i, kzb kzbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, kzbVar, z);
                kzbVar.f = true;
                return kzbVar;
            default:
                return super.f(i, kzbVar, z);
        }
    }

    @Override // zr4, nzb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nzb nzbVar = this.e;
                int k = nzbVar.k(i, i2, z);
                return k == -1 ? nzbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // zr4, nzb
    public final mzb m(int i, mzb mzbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, mzbVar, j);
                mzbVar.j = true;
                return mzbVar;
            default:
                return super.m(i, mzbVar, j);
        }
    }
}
