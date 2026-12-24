// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ryd extends cu2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ eu2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ryd(eu2 eu2Var, byte b) {
        super(eu2Var, (byte) 0);
        this.f = b;
        this.h = eu2Var;
    }

    @Override // cu2
    public final Object b(int i) {
        byte b = this.f;
        eu2 eu2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = eu2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new f0e(eu2Var, i);
            default:
                Object[] objArr2 = eu2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
