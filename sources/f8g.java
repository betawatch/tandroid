// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f8g extends fr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ hr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f8g(hr2 hr2Var, byte b) {
        super(hr2Var, (byte) 0);
        this.f = b;
        this.h = hr2Var;
    }

    @Override // fr2
    public final Object b(int i) {
        byte b = this.f;
        hr2 hr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = hr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new t9g(hr2Var, i);
            default:
                Object[] objArr2 = hr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
