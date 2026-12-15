// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class goa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ioa b;

    public /* synthetic */ goa(ioa ioaVar, byte b) {
        this.a = b;
        this.b = ioaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ioa ioaVar = this.b;
        switch (b) {
            case 0:
                ioaVar.post(new goa(ioaVar, b2));
                break;
            default:
                ioaVar.c0.N0 = true;
                ioaVar.I.clear();
                ioaVar.J.clear();
                ioaVar.K.clear();
                ioaVar.invalidate();
                break;
        }
    }
}
