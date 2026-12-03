// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tjd extends zq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ br2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tjd(br2 br2Var, byte b) {
        super(br2Var, (char) 0);
        this.f = b;
        this.h = br2Var;
    }

    @Override // zq2
    public final Object b(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = br2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new tkd(br2Var, i);
            default:
                Object[] objArr2 = br2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
