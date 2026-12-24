// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements hl6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae4 b;

    public /* synthetic */ qd4(ae4 ae4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        byte b = this.a;
        ae4 ae4Var = this.b;
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 2:
                cx8Var.L(ae4Var.P);
                break;
            default:
                cx8Var.D(ae4Var.R);
                break;
        }
    }
}
