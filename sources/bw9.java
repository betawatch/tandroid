// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o89 b;

    public /* synthetic */ bw9(o89 o89Var, byte b) {
        this.a = b;
        this.b = o89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        o89 o89Var = this.b;
        switch (b) {
            case 0:
                ((cy9) o89Var.b).i.post(new sx9(o89Var, exc, (byte) 0));
                break;
            default:
                ((cy9) o89Var.b).i.post(new sx9(o89Var, exc, (byte) 1));
                break;
        }
    }
}
