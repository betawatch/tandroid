// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu3 b;

    public /* synthetic */ ev0(hu3 hu3Var, byte b) {
        this.a = b;
        this.b = hu3Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        hu3 hu3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(hu3Var);
                gl.e3((Runnable) obj, 80L);
                break;
            default:
                hu3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
