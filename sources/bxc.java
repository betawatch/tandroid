// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxc b;
    public final /* synthetic */ int c;

    public /* synthetic */ bxc(gxc gxcVar, int i, byte b) {
        this.a = b;
        this.b = gxcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new bxc(gxcVar, i, (byte) 2));
                break;
            case 1:
                bm.f3(new bxc(gxcVar, i, (byte) 3));
                break;
            case 2:
                gxcVar.c(i);
                break;
            default:
                gxcVar.a(i);
                break;
        }
    }
}
