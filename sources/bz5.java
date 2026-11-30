// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz5 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;

    public /* synthetic */ bz5(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        he8 he8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                he8Var.m0(num);
                break;
            default:
                he8Var.l0(num);
                break;
        }
    }
}
