// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eod extends ur2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eod(wr2 wr2Var, byte b) {
        super(wr2Var, (char) 0);
        this.f = b;
        this.h = wr2Var;
    }

    @Override // ur2
    public final Object b(int i) {
        byte b = this.f;
        wr2 wr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = wr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new epd(wr2Var, i);
            default:
                Object[] objArr2 = wr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
