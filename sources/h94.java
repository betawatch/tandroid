// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class h94 implements re6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q94 b;

    public /* synthetic */ h94(q94 q94Var, byte b) {
        this.a = b;
        this.b = q94Var;
    }

    @Override // re6
    public final void invoke(Object obj) {
        byte b = this.a;
        q94 q94Var = this.b;
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 2:
                vo8Var.K(q94Var.P);
                break;
            default:
                vo8Var.C(q94Var.R);
                break;
        }
    }
}
