// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class idc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ idc(pdc pdcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = pdcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.s0(bArr);
                break;
            default:
                pdcVar.B0();
                pdcVar.W = bArr;
                pdcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                pdc pdcVar2 = new pdc(9, pdcVar.V);
                pdcVar2.I = pdcVar.I;
                pdcVar2.H = pdcVar.H;
                pdcVar.presentFragment(pdcVar2, true);
                break;
        }
    }
}
