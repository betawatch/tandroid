// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cm6 extends pr4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm6(wxb wxbVar, byte b) {
        super(wxbVar);
        this.f = b;
    }

    @Override // pr4, wxb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wxb wxbVar = this.e;
                int e = wxbVar.e(i, i2, z);
                return e == -1 ? wxbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // pr4, wxb
    public final txb f(int i, txb txbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, txbVar, z);
                txbVar.f = true;
                return txbVar;
            default:
                return super.f(i, txbVar, z);
        }
    }

    @Override // pr4, wxb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wxb wxbVar = this.e;
                int k = wxbVar.k(i, i2, z);
                return k == -1 ? wxbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // pr4, wxb
    public final vxb m(int i, vxb vxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, vxbVar, j);
                vxbVar.j = true;
                return vxbVar;
            default:
                return super.m(i, vxbVar, j);
        }
    }
}
