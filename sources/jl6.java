// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jl6 extends xq4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl6(cxb cxbVar, byte b) {
        super(cxbVar);
        this.f = b;
    }

    @Override // xq4, cxb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cxb cxbVar = this.e;
                int e = cxbVar.e(i, i2, z);
                return e == -1 ? cxbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // xq4, cxb
    public final zwb f(int i, zwb zwbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zwbVar, z);
                zwbVar.f = true;
                return zwbVar;
            default:
                return super.f(i, zwbVar, z);
        }
    }

    @Override // xq4, cxb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cxb cxbVar = this.e;
                int k = cxbVar.k(i, i2, z);
                return k == -1 ? cxbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // xq4, cxb
    public final bxb m(int i, bxb bxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bxbVar, j);
                bxbVar.j = true;
                return bxbVar;
            default:
                return super.m(i, bxbVar, j);
        }
    }
}
