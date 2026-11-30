// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lk6 extends aq4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk6(xvb xvbVar, byte b) {
        super(xvbVar);
        this.f = b;
    }

    @Override // aq4, xvb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xvb xvbVar = this.e;
                int e = xvbVar.e(i, i2, z);
                return e == -1 ? xvbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // aq4, xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, uvbVar, z);
                uvbVar.f = true;
                return uvbVar;
            default:
                return super.f(i, uvbVar, z);
        }
    }

    @Override // aq4, xvb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xvb xvbVar = this.e;
                int k = xvbVar.k(i, i2, z);
                return k == -1 ? xvbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // aq4, xvb
    public final wvb m(int i, wvb wvbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, wvbVar, j);
                wvbVar.j = true;
                return wvbVar;
            default:
                return super.m(i, wvbVar, j);
        }
    }
}
