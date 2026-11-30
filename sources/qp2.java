// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qp2 extends sp2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ up2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp2(up2 up2Var, byte b) {
        super(up2Var);
        this.f = b;
        this.h = up2Var;
    }

    @Override // sp2
    public final Object a(int i) {
        byte b = this.f;
        up2 up2Var = this.h;
        switch (b) {
            case 0:
                return up2Var.g(i);
            case 1:
                return new tp2(up2Var, i);
            default:
                return up2Var.l(i);
        }
    }
}
