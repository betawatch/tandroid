// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ lcc(scc sccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = sccVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.r0(bArr);
                break;
            default:
                sccVar.A0();
                sccVar.W = bArr;
                sccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                scc sccVar2 = new scc(9, sccVar.V);
                sccVar2.I = sccVar.I;
                sccVar2.H = sccVar.H;
                sccVar.presentFragment(sccVar2, true);
                break;
        }
    }
}
