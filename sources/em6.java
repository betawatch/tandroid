// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class em6 extends dr4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em6(zye zyeVar, byte b) {
        super(zyeVar);
        this.f = b;
    }

    @Override // dr4, zye
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zye zyeVar = this.e;
                int e = zyeVar.e(i, i2, z);
                return e == -1 ? zyeVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // dr4, zye
    public final wye f(int i, wye wyeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, wyeVar, z);
                wyeVar.f = true;
                return wyeVar;
            default:
                return super.f(i, wyeVar, z);
        }
    }

    @Override // dr4, zye
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zye zyeVar = this.e;
                int k = zyeVar.k(i, i2, z);
                return k == -1 ? zyeVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // dr4, zye
    public final yye m(int i, yye yyeVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, yyeVar, j);
                yyeVar.j = true;
                return yyeVar;
            default:
                return super.m(i, yyeVar, j);
        }
    }
}
