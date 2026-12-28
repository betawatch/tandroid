// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ap6 extends qt4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap6(cne cneVar, byte b) {
        super(cneVar);
        this.f = b;
    }

    @Override // qt4, cne
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cne cneVar = this.e;
                int e = cneVar.e(i, i2, z);
                return e == -1 ? cneVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // qt4, cne
    public final zme f(int i, zme zmeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zmeVar, z);
                zmeVar.f = true;
                return zmeVar;
            default:
                return super.f(i, zmeVar, z);
        }
    }

    @Override // qt4, cne
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cne cneVar = this.e;
                int k = cneVar.k(i, i2, z);
                return k == -1 ? cneVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // qt4, cne
    public final bne m(int i, bne bneVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bneVar, j);
                bneVar.j = true;
                return bneVar;
            default:
                return super.m(i, bneVar, j);
        }
    }
}
