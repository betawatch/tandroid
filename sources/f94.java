// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class f94 implements pe6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o94 b;

    public /* synthetic */ f94(o94 o94Var, byte b) {
        this.a = b;
        this.b = o94Var;
    }

    @Override // pe6
    public final void invoke(Object obj) {
        byte b = this.a;
        o94 o94Var = this.b;
        so8 so8Var = (so8) obj;
        switch (b) {
            case 2:
                so8Var.K(o94Var.P);
                break;
            default:
                so8Var.C(o94Var.R);
                break;
        }
    }
}
