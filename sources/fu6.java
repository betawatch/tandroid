// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fu6 extends rw4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu6(uac uacVar, byte b) {
        super(uacVar);
        this.f = b;
    }

    @Override // rw4, uac
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uac uacVar = this.e;
                int e = uacVar.e(i, i2, z);
                return e == -1 ? uacVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // rw4, uac
    public final rac f(int i, rac racVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, racVar, z);
                racVar.f = true;
                return racVar;
            default:
                return super.f(i, racVar, z);
        }
    }

    @Override // rw4, uac
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uac uacVar = this.e;
                int k = uacVar.k(i, i2, z);
                return k == -1 ? uacVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // rw4, uac
    public final tac m(int i, tac tacVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, tacVar, j);
                tacVar.j = true;
                return tacVar;
            default:
                return super.m(i, tacVar, j);
        }
    }
}
