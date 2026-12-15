// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class god extends ur2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ god(wr2 wr2Var, byte b) {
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
                return new gpd(wr2Var, i);
            default:
                Object[] objArr2 = wr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
