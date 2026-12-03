// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dhd extends ar2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dhd(cr2 cr2Var, byte b) {
        super(cr2Var, (byte) 0);
        this.f = b;
        this.h = cr2Var;
    }

    @Override // ar2
    public final Object b(int i) {
        byte b = this.f;
        cr2 cr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = cr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new uid(cr2Var, i);
            default:
                Object[] objArr2 = cr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
