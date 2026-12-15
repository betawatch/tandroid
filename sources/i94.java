// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i94 implements se6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r94 b;

    public /* synthetic */ i94(r94 r94Var, byte b) {
        this.a = b;
        this.b = r94Var;
    }

    @Override // se6
    public final void invoke(Object obj) {
        byte b = this.a;
        r94 r94Var = this.b;
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 2:
                wo8Var.K(r94Var.P);
                break;
            default:
                wo8Var.C(r94Var.R);
                break;
        }
    }
}
