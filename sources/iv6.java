// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iv6 extends px4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iv6(awd awdVar, byte b) {
        super(awdVar);
        this.f = b;
    }

    @Override // px4, awd
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                awd awdVar = this.e;
                int e = awdVar.e(i, i2, z);
                return e == -1 ? awdVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // px4, awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, xvdVar, z);
                xvdVar.f = true;
                return xvdVar;
            default:
                return super.f(i, xvdVar, z);
        }
    }

    @Override // px4, awd
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                awd awdVar = this.e;
                int k = awdVar.k(i, i2, z);
                return k == -1 ? awdVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // px4, awd
    public final zvd m(int i, zvd zvdVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, zvdVar, j);
                zvdVar.j = true;
                return zvdVar;
            default:
                return super.m(i, zvdVar, j);
        }
    }
}
