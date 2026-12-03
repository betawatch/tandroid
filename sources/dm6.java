// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dm6 extends qr4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm6(xxb xxbVar, byte b) {
        super(xxbVar);
        this.f = b;
    }

    @Override // qr4, xxb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xxb xxbVar = this.e;
                int e = xxbVar.e(i, i2, z);
                return e == -1 ? xxbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // qr4, xxb
    public final uxb f(int i, uxb uxbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, uxbVar, z);
                uxbVar.f = true;
                return uxbVar;
            default:
                return super.f(i, uxbVar, z);
        }
    }

    @Override // qr4, xxb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xxb xxbVar = this.e;
                int k = xxbVar.k(i, i2, z);
                return k == -1 ? xxbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // qr4, xxb
    public final wxb m(int i, wxb wxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, wxbVar, j);
                wxbVar.j = true;
                return wxbVar;
            default:
                return super.m(i, wxbVar, j);
        }
    }
}
