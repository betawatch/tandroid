// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
