// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mhc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ hhc(mhc mhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = mhcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                mhcVar.n0(bArr);
                break;
            default:
                mhcVar.x0();
                mhcVar.V = bArr;
                mhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                mhc mhcVar2 = new mhc(9, mhcVar.U);
                mhcVar2.K = mhcVar.K;
                mhcVar2.J = mhcVar.J;
                mhcVar.presentFragment(mhcVar2, true);
                break;
        }
    }
}
