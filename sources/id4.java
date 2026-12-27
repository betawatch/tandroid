// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class id4 implements zk6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd4 b;

    public /* synthetic */ id4(sd4 sd4Var, byte b) {
        this.a = b;
        this.b = sd4Var;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        sd4 sd4Var = this.b;
        xv8 xv8Var = (xv8) obj;
        switch (b) {
            case 2:
                xv8Var.L(sd4Var.P);
                break;
            default:
                xv8Var.D(sd4Var.R);
                break;
        }
    }
}
