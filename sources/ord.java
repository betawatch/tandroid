// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ord extends sr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ur2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ord(ur2 ur2Var, byte b) {
        super(ur2Var, (char) 0);
        this.f = b;
        this.h = ur2Var;
    }

    @Override // sr2
    public final Object b(int i) {
        byte b = this.f;
        ur2 ur2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = ur2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new osd(ur2Var, i);
            default:
                Object[] objArr2 = ur2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
