// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ v26(x26 x26Var, boolean z, byte b) {
        this.a = b;
        this.b = x26Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x26 x26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new v26(x26Var, z, (byte) 1));
                break;
            default:
                x26Var.setJoinRequest(z);
                break;
        }
    }
}
