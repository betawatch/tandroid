// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us8 b;

    public /* synthetic */ qp9(us8 us8Var, byte b) {
        this.a = b;
        this.b = us8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                ((tr9) us8Var.b).i.post(new jr9(us8Var, exc, (byte) 0));
                break;
            default:
                ((tr9) us8Var.b).i.post(new jr9(us8Var, exc, (byte) 1));
                break;
        }
    }
}
