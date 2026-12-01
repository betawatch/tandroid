// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ncc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ ncc(ucc uccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = uccVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.s0(bArr);
                break;
            default:
                uccVar.B0();
                uccVar.W = bArr;
                uccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                ucc uccVar2 = new ucc(9, uccVar.V);
                uccVar2.I = uccVar.I;
                uccVar2.H = uccVar.H;
                uccVar.presentFragment(uccVar2, true);
                break;
        }
    }
}
