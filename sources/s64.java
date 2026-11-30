// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class s64 implements e96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b74 b;

    public /* synthetic */ s64(b74 b74Var, byte b) {
        this.a = b;
        this.b = b74Var;
    }

    @Override // e96
    public final void invoke(Object obj) {
        byte b = this.a;
        b74 b74Var = this.b;
        di8 di8Var = (di8) obj;
        switch (b) {
            case 2:
                di8Var.K(b74Var.P);
                break;
            default:
                di8Var.C(b74Var.R);
                break;
        }
    }
}
