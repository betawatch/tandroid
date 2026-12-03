// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ hdc(odc odcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = odcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.s0(bArr);
                break;
            default:
                odcVar.B0();
                odcVar.W = bArr;
                odcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                odc odcVar2 = new odc(9, odcVar.V);
                odcVar2.I = odcVar.I;
                odcVar2.H = odcVar.H;
                odcVar.presentFragment(odcVar2, true);
                break;
        }
    }
}
