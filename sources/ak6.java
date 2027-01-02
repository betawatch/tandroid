// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ak6 extends jp4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak6(dze dzeVar, byte b) {
        super(dzeVar);
        this.f = b;
    }

    @Override // jp4, dze
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dze dzeVar = this.e;
                int e = dzeVar.e(i, i2, z);
                return e == -1 ? dzeVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // jp4, dze
    public final aze f(int i, aze azeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, azeVar, z);
                azeVar.f = true;
                return azeVar;
            default:
                return super.f(i, azeVar, z);
        }
    }

    @Override // jp4, dze
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dze dzeVar = this.e;
                int k = dzeVar.k(i, i2, z);
                return k == -1 ? dzeVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // jp4, dze
    public final cze m(int i, cze czeVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, czeVar, j);
                czeVar.j = true;
                return czeVar;
            default:
                return super.m(i, czeVar, j);
        }
    }
}
