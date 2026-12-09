// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rjd extends jr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ lr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rjd(lr2 lr2Var, byte b) {
        super(lr2Var, (byte) 0);
        this.f = b;
        this.h = lr2Var;
    }

    @Override // jr2
    public final Object b(int i) {
        byte b = this.f;
        lr2 lr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = lr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ild(lr2Var, i);
            default:
                Object[] objArr2 = lr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
