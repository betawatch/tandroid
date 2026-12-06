// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tm6 extends bs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm6(uzb uzbVar, byte b) {
        super(uzbVar);
        this.f = b;
    }

    @Override // bs4, uzb
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uzb uzbVar = this.e;
                int e = uzbVar.e(i, i2, z);
                return e == -1 ? uzbVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // bs4, uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, rzbVar, z);
                rzbVar.f = true;
                return rzbVar;
            default:
                return super.f(i, rzbVar, z);
        }
    }

    @Override // bs4, uzb
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uzb uzbVar = this.e;
                int k = uzbVar.k(i, i2, z);
                return k == -1 ? uzbVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // bs4, uzb
    public final tzb m(int i, tzb tzbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, tzbVar, j);
                tzbVar.j = true;
                return tzbVar;
            default:
                return super.m(i, tzbVar, j);
        }
    }
}
