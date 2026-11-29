// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ck6 extends aq4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck6(cvb cvbVar, byte b) {
        super(cvbVar);
        this.f = b;
    }

    @Override // aq4, cvb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cvb cvbVar = this.e;
                int e = cvbVar.e(i, i2, z);
                return e == -1 ? cvbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // aq4, cvb
    public final zub f(int i, zub zubVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zubVar, z);
                zubVar.f = true;
                return zubVar;
            default:
                return super.f(i, zubVar, z);
        }
    }

    @Override // aq4, cvb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cvb cvbVar = this.e;
                int k = cvbVar.k(i, i2, z);
                return k == -1 ? cvbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // aq4, cvb
    public final bvb m(int i, bvb bvbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bvbVar, j);
                bvbVar.j = true;
                return bvbVar;
            default:
                return super.m(i, bvbVar, j);
        }
    }
}
