// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class meg extends gr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ir2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ meg(ir2 ir2Var, byte b) {
        super(ir2Var, (char) 0);
        this.f = b;
        this.h = ir2Var;
    }

    @Override // gr2
    public final Object b(int i) {
        byte b = this.f;
        ir2 ir2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = ir2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new lfg(ir2Var, i);
            default:
                Object[] objArr2 = ir2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
