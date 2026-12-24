// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pv6 extends vx4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv6(wcc wccVar, byte b) {
        super(wccVar);
        this.f = b;
    }

    @Override // vx4, wcc
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wcc wccVar = this.e;
                int e = wccVar.e(i, i2, z);
                return e == -1 ? wccVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // vx4, wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, tccVar, z);
                tccVar.f = true;
                return tccVar;
            default:
                return super.f(i, tccVar, z);
        }
    }

    @Override // vx4, wcc
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wcc wccVar = this.e;
                int k = wccVar.k(i, i2, z);
                return k == -1 ? wccVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // vx4, wcc
    public final vcc m(int i, vcc vccVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, vccVar, j);
                vccVar.j = true;
                return vccVar;
            default:
                return super.m(i, vccVar, j);
        }
    }
}
