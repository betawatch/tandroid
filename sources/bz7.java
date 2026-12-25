// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz7 b;

    public /* synthetic */ bz7(hz7 hz7Var, byte b) {
        this.a = b;
        this.b = hz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hz7 hz7Var = this.b;
        switch (b) {
            case 0:
                cn.x1(hz7Var.k1);
                break;
            default:
                cn.I3(hz7Var.l1.getEditText());
                break;
        }
    }
}
