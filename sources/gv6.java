// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gv6 extends ox4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv6(nud nudVar, byte b) {
        super(nudVar);
        this.f = b;
    }

    @Override // ox4, nud
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nud nudVar = this.e;
                int e = nudVar.e(i, i2, z);
                return e == -1 ? nudVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // ox4, nud
    public final kud f(int i, kud kudVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, kudVar, z);
                kudVar.f = true;
                return kudVar;
            default:
                return super.f(i, kudVar, z);
        }
    }

    @Override // ox4, nud
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nud nudVar = this.e;
                int k = nudVar.k(i, i2, z);
                return k == -1 ? nudVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // ox4, nud
    public final mud m(int i, mud mudVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, mudVar, j);
                mudVar.j = true;
                return mudVar;
            default:
                return super.m(i, mudVar, j);
        }
    }
}
